package com.drone.simulator.network;

import com.drone.simulator.model.Drone;
import com.drone.simulator.model.SimulatorMap;
import com.drone.simulator.concurrent.DroneWorker;
import com.drone.simulator.concurrent.DisplayWorker;
import com.drone.simulator.utils.FileConfigReader;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Gestionnaire de connexion client ct serveur.
 * Reoit la configuration, excute la simulation concurrente, renvoie les rsultats.
 */
public class ServerConnectionHandler implements Runnable {

    private final Socket socket;

    public ServerConnectionHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        String clientAddr = socket.getInetAddress().getHostAddress();

        try (BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true)) {

            System.out.println("[HANDLER] Rception configuration de " + clientAddr + "...");

            // Lecture des lignes envoyes par le client
            List<String> lines = new ArrayList<>();
            String line;
            while ((line = input.readLine()) != null && !line.equals("END")) {
                lines.add(line);
            }

            if (lines.isEmpty()) {
                output.println("ERROR: Aucune donne reue.");
                return;
            }

            // Parsing de la configuration
            FileConfigReader reader = new FileConfigReader();
            try {
                reader.readFromLines(lines);
            } catch (IllegalArgumentException e) {
                output.println("ERROR: " + e.getMessage());
                return;
            }

            List<Drone> drones = reader.getDrones();
            SimulatorMap map = new SimulatorMap(reader.getMapWidth(), reader.getMapHeight());
            map.generateObstacles(drones);
            map.placeDrones(drones);

            System.out.println("[HANDLER] Dmarrage simulation pour " + drones.size() + " drone(s)...");

            // Simulation concurrente
            ReentrantLock lock = new ReentrantLock();
            Condition cond = lock.newCondition();
            CountDownLatch latch = new CountDownLatch(drones.size());

            DisplayWorker display = new DisplayWorker(map, drones, lock, cond);
            display.start();

            for (Drone drone : drones) {
                new DroneWorker(drone, map, lock, cond, latch).start();
            }

            latch.await();
            display.stopDisplay();
            display.join(500);

            // Envoi des rsultats au client
            output.println("SUCCESS");
            for (Drone drone : drones) {
                output.println(drone.getX() + " " + drone.getY() + " " + drone.getOrientation());
            }
            output.println("END");

            System.out.println("[HANDLER] Rsultats envoys  " + clientAddr);

        } catch (IOException e) {
            System.err.println("[HANDLER] Erreur rseau : " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[HANDLER] Simulation interrompue.");
        } finally {
            try { socket.close(); } catch (IOException ignored) {}
        }
    }
}
