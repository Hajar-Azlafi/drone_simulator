package com.drone.simulator.network;

import com.drone.simulator.model.Drone;
import com.drone.simulator.utils.FileConfigReader;

import java.io.*;
import java.net.Socket;
import java.util.List;

/**
 * Client TCP pour la version communicante.
 * Lit drones.txt, envoie la configuration au serveur, affiche les rsultats.
 */
public class DroneClient {

    private static final String HOST    = "localhost";
    private static final int    PORT    = 5000;
    private static final String CONFIG  = "drones.txt";

    public void run() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     MODE CLIENT - Connexion au serveur");
        System.out.println("=".repeat(50));

        // Chargement de la configuration locale
        FileConfigReader reader = new FileConfigReader();
        List<Drone> drones;
        int width, height;

        try {
            reader.readConfiguration(CONFIG);
            drones = reader.getDrones();
            width  = reader.getMapWidth();
            height = reader.getMapHeight();
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("[CLIENT] Erreur fichier : " + e.getMessage());
            return;
        }

        // Connexion et communication avec le serveur
        try (Socket socket = new Socket(HOST, PORT);
             PrintWriter output = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("[CLIENT] Connect  " + HOST + ":" + PORT);

            // Envoi de la configuration
            output.println(width + " " + height);
            for (Drone drone : drones) {
                output.println(drone.getX() + " " + drone.getY() + " "
                        + drone.getOrientation() + " " + drone.getCommands());
            }
            output.println("END");

            System.out.println("[CLIENT] Configuration envoye. Attente des rsultats...");

            // Rception des rsultats
            String status = input.readLine();
            if ("SUCCESS".equals(status)) {
                System.out.println("\n[CLIENT] Simulation russie !");
                System.out.println("=".repeat(50));
                System.out.println("  POSITIONS FINALES REUES DU SERVEUR");
                System.out.println("=".repeat(50));

                String resultLine;
                int i = 0;
                while ((resultLine = input.readLine()) != null && !resultLine.equals("END")) {
                    System.out.println("  Drone " + i + " : " + resultLine);
                    i++;
                }
                System.out.println("=".repeat(50));
            } else {
                System.err.println("[CLIENT] Erreur serveur : " + status);
            }

        } catch (IOException e) {
            System.err.println("[CLIENT] Impossible de se connecter  " + HOST + ":" + PORT);
            System.err.println("   Assurez-vous que le serveur est lanc (Mode 3).");
        }
    }
}
