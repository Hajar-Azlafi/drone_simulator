package com.drone.simulator.concurrent;

import com.drone.simulator.model.Drone;
import com.drone.simulator.model.SimulatorMap;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Thread ddi  l'affichage en continu de la carte pour la version concurrente.
 *
 * Le DisplayWorker s'excute en parallle des DroneWorkers.
 * Il rafrachit la carte toutes les 100 ms (ou ds qu'un drone signale un mouvement).
 *
 * Synchronisation :
 *  - ReentrantLock + Condition : attend le signal des DroneWorkers (avec timeout de 100 ms)
 *  - synchronized (map) : pour lire la carte de faon cohrente pendant l'affichage
 *
 * Le thread s'arrte quand {@code stop()} est appel.
 */
public class DisplayWorker extends Thread {

    //  Attributs 

    /** La carte partage  afficher. */
    private final SimulatorMap map;

    /** Liste de tous les drones (pour afficher leurs positions dans l'en-tte). */
    private final List<Drone> drones;

    /** Verrou partag avec les DroneWorkers. */
    private final ReentrantLock displayLock;

    /** Condition signale par les DroneWorkers aprs chaque mouvement. */
    private final Condition displayCondition;

    /** Indicateur d'arrt du thread. volatile pour la visibilit entre threads. */
    private volatile boolean running = true;

    /** Frquence de rafrachissement maximale en ms (si pas de signal). */
    private static final int REFRESH_INTERVAL_MS = 100;

    //  Constructeur 

    /**
     * Cre le thread d'affichage.
     *
     * @param map              la carte  afficher
     * @param drones           la liste des drones
     * @param displayLock      verrou partag avec les DroneWorkers
     * @param displayCondition condition  attendre
     */
    public DisplayWorker(SimulatorMap map, List<Drone> drones,
                         ReentrantLock displayLock, Condition displayCondition) {
        super("DisplayWorker");
        this.map              = map;
        this.drones           = drones;
        this.displayLock      = displayLock;
        this.displayCondition = displayCondition;
        // Thread dmon : s'arrte si le programme principal se termine
        setDaemon(true);
    }

    //  Mthode run 

    /**
     * Boucle principale du thread d'affichage.
     * Attend un signal ou un timeout, puis rafrachit la carte.
     */
    @Override
    public void run() {
        while (running) {
            displayLock.lock();
            try {
                // Attendre un signal des drones (ou timeout de 100 ms)
                displayCondition.await(REFRESH_INTERVAL_MS, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } finally {
                displayLock.unlock();
            }

            if (running) {
                refresh();
            }
        }

        // Affichage final aprs arrt
        refresh();
    }

    //  Affichage 

    /**
     * Efface l'cran et redessine la carte avec les positions actuelles des drones.
     */
    private void refresh() {
        clearScreen();

        System.out.println("");
        System.out.println("       MODE CONCURRENT - Simulation en cours");
        System.out.println("");

        // Affichage des positions courantes de chaque drone
        for (Drone drone : drones) {
            System.out.println("  Drone " + drone.getId()
                    + " : " + drone.getPosition()
                    + " | Commandes : " + drone.getCommands());
        }
        System.out.println();

        // Affichage de la carte (synchronis pour la cohrence)
        synchronized (map) {
            map.display();
        }

        System.out.println();
    }

    /**
     * Efface le terminal en utilisant les squences d'chappement ANSI.
     */
    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    //  Contrle du thread 

    /**
     * Demande l'arrt propre du thread d'affichage.
     * Le thread terminera sa boucle courante avant de s'arrter.
     */
    public void stopDisplay() {
        running = false;
        // Rveiller le thread s'il est en attente sur la condition
        displayLock.lock();
        try {
            displayCondition.signalAll();
        } finally {
            displayLock.unlock();
        }
    }
}
