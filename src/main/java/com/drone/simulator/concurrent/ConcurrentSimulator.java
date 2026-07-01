package com.drone.simulator.concurrent;

import com.drone.simulator.model.Drone;
import com.drone.simulator.model.SimulatorMap;
import com.drone.simulator.utils.FileConfigReader;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Version 2 : Simulateur Concurrent (multithread).
 * Chaque drone s'excute dans son propre thread simultanment.
 */
public class ConcurrentSimulator {

    private static final String DEFAULT_CONFIG = "drones.txt";

    private SimulatorMap map;
    private List<Drone> drones;

    public void run() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     MODE CONCURRENT - Simulation Multithread");
        System.out.println("=".repeat(50));

        if (!loadConfiguration(DEFAULT_CONFIG)) return;

        map.generateObstacles(drones);
        map.placeDrones(drones);

        ReentrantLock displayLock = new ReentrantLock();
        Condition displayCondition = displayLock.newCondition();
        CountDownLatch latch = new CountDownLatch(drones.size());

        DisplayWorker displayWorker = new DisplayWorker(map, drones, displayLock, displayCondition);
        displayWorker.start();

        for (Drone drone : drones) {
            new DroneWorker(drone, map, displayLock, displayCondition, latch).start();
        }

        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        displayWorker.stopDisplay();
        try { displayWorker.join(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("  POSITIONS FINALES DES DRONES");
        System.out.println("=".repeat(50));
        for (Drone drone : drones) {
            System.out.println("  Drone " + drone.getId() + " : " + drone.getPosition());
        }
        System.out.println("=".repeat(50));
    }

    private boolean loadConfiguration(String filename) {
        FileConfigReader reader = new FileConfigReader();
        try {
            reader.readConfiguration(filename);
            this.drones = reader.getDrones();
            this.map = new SimulatorMap(reader.getMapWidth(), reader.getMapHeight());
            return true;
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("[ERREUR] " + e.getMessage());
            return false;
        }
    }
}
