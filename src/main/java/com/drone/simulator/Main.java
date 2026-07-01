package com.drone.simulator;

import com.drone.simulator.basic.BasicSimulator;
import com.drone.simulator.concurrent.ConcurrentSimulator;
import com.drone.simulator.network.DroneClient;
import com.drone.simulator.network.DroneServer;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * Point d'entre principal du Simulateur de Flotte de Drones.
 *
 * Affiche un menu permettant de choisir entre :
 *   1. Mode Basique      (squentiel, fichier drones.txt)
 *   2. Mode Concurrent   (multithread, fichier drones.txt)
 *   3. Mode Serveur      (coute TCP port 5000)
 *   4. Mode Client       (connexion TCP au serveur)
 *   5. Quitter
 */
public class Main {

    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {
            // If UTF-8 not supported (very unlikely), keep default encoding
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choix : ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> new BasicSimulator().run();
                case "2" -> new ConcurrentSimulator().run();
                case "3" -> new DroneServer().start();
                case "4" -> new DroneClient().run();
                case "5" -> {
                    System.out.println("\nAu revoir !");
                    running = false;
                }
                default  -> System.out.println("[ERREUR] Choix invalide. Entrez 1, 2, 3, 4 ou 5.\n");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("       SIMULATEUR DE FLOTTE DE DRONES");
        System.out.println("=".repeat(50));
        System.out.println("  1. Mode Basique   (squentiel)");
        System.out.println("  2. Mode Concurrent (multithread)");
        System.out.println("  3. Mode Serveur   (TCP port 5000)");
        System.out.println("  4. Mode Client    (connexion serveur)");
        System.out.println("  5. Quitter");
        System.out.println("=".repeat(50));
    }
}
