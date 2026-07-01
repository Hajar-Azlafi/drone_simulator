package com.drone.simulator.basic;

import com.drone.simulator.model.Drone;
import com.drone.simulator.model.SimulatorMap;
import com.drone.simulator.utils.FileConfigReader;

import java.io.IOException;
import java.util.List;

/**
 * Version 1 : Simulateur Basique (squentiel).
 *
 * Sortie console conforme au cahier des charges (voir images PDF) :
 *
 *   Rsultats du Simulateur Basique
 *   ================================
 *   Initialisation de la carte (20x20)...
 *
 *   Drone 0 : Position initiale : 0 5 N | Commandes : LMLMLMLMM
 *   ===========================================
 *   Hauteur carte : 20 lageur carte : 20
 *   position drone : 0 5 N
 *   Commande : LMLMLMLMM
 *   ====================
 *   [carte]
 *   ====================
 *
 *   Position du drone 0 : 5 5 W
 *   Position du drone 0 : 4 5 W
 *   ...
 *
 *   Positions finales des drones:
 *   Drone 0 : 1 3 S
 *   Drone 1 : 5 1 E
 */
public class BasicSimulator {

    private static final String DEFAULT_CONFIG = "drones.txt";
    private static final int    COMMAND_DELAY  = 200; // ms entre chaque commande

    private SimulatorMap map;
    private List<Drone>  drones;

    //  Point d'entre 

    public void run() {
        // En-tte (format exact de l'image)
        System.out.println("\nRsultats du Simulateur Basique");
        System.out.println("================================");

        if (!loadConfiguration(DEFAULT_CONFIG)) return;

        System.out.println("\nInitialisation de la carte ("
                + map.getWidth() + "x" + map.getHeight() + ")...");

        // Gnration des obstacles sans craser les positions initiales
        map.generateObstacles(drones);

        // Excution squentielle drone par drone
        executeAllDrones();

        // Rsultats finaux
        displayFinalResults();
    }

    //  Chargement de la configuration 

    private boolean loadConfiguration(String filename) {
        FileConfigReader reader = new FileConfigReader();
        try {
            reader.readConfiguration(filename);
            this.drones = reader.getDrones();
            this.map    = new SimulatorMap(reader.getMapWidth(), reader.getMapHeight());
            return true;
        } catch (IOException e) {
            System.err.println("[ERREUR] Fichier introuvable : " + e.getMessage());
            System.err.println("   Crez '" + filename + "' dans le rpertoire courant.");
            return false;
        } catch (IllegalArgumentException e) {
            System.err.println("[ERREUR] Format invalide : " + e.getMessage());
            return false;
        }
    }

    //  Excution squentielle 

    /**
     * Excute les commandes de tous les drones l'un aprs l'autre.
     */
    private void executeAllDrones() {
        for (Drone drone : drones) {
            executeSingleDrone(drone);
        }
    }

    /**
     * Excute toutes les commandes d'un seul drone.
     *
     * Format de sortie (image 2 & 3 du PDF) :
     *   Drone N : Position initiale : x y O | Commandes : XXXX
     *   ===========================================
     *   Hauteur carte : H lageur carte : W
     *   position drone : x y O
     *   Commande : XXXX
     *   ====================
     *   [carte]
     *   ====================
     *   Position du drone N : ...   (aprs chaque commande)
     *   ...
     */
    private void executeSingleDrone(Drone drone) {
        // 1. En-tte du drone
        System.out.println("\nDrone " + drone.getId()
                + " : Position initiale : " + drone.getPosition()
                + " | Commandes : " + drone.getCommands());
        System.out.println("===========================================");

        // 2. Placement initial du drone sur la carte
        map.placeDrone(drone);

        // 3. En-tte carte + affichage initial (conforme  l'image)
        System.out.println("Hauteur carte : " + map.getHeight()
                + " lageur carte : " + map.getWidth());
        System.out.println("position drone : " + drone.getPosition());
        System.out.println("Commande : " + drone.getCommands());
        map.display();
        System.out.println();

        // 4. Excution commande par commande avec affichage de la position
        for (char cmd : drone.getCommands().toCharArray()) {
            // Effacer l'ancienne position du drone sur la grille
            map.clearDrone(drone);

            // Excuter la commande (rotation ou dplacement)
            drone.executeCommand(cmd, map);

            // Replacer le drone  la nouvelle position
            map.placeDrone(drone);

            // Afficher la nouvelle position (format image)
            System.out.println("Position du drone " + drone.getId()
                    + " : " + drone.getPosition());

            sleep(COMMAND_DELAY);
        }

        System.out.println("...");

        // 5. Effacer le drone de la carte pour le prochain drone
        map.clearDrone(drone);
    }

    //  Rsultats finaux 

    /**
     * Affiche les positions finales de tous les drones.
     * Format : "Positions finales des drones:\nDrone 0 : x y O\n..."
     */
    private void displayFinalResults() {
        System.out.println("\nPositions finales des drones:");
        for (Drone drone : drones) {
            System.out.println("Drone " + drone.getId() + " : " + drone.getPosition());
        }
    }

    //  Utilitaire 

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
