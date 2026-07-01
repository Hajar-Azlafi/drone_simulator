package com.drone.simulator.concurrent;

import com.drone.simulator.model.Drone;
import com.drone.simulator.model.SimulatorMap;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Thread d'excution pour un drone dans la version concurrente.
 *
 * Chaque DroneWorker excute les commandes de son drone dans un thread spar.
 * Aprs chaque commande, il notifie le thread d'affichage (DisplayWorker)
 * afin que la carte soit rafrachie.
 *
 * Synchronisation :
 *  - ReentrantLock + Condition : pour notifier le DisplayWorker aprs chaque commande
 *  - synchronized (SimulatorMap) : pour protger l'accs concurrent  la carte
 *  - CountDownLatch : pour signaler au simulateur que ce drone a termin
 */
public class DroneWorker extends Thread {

    //  Attributs 

    /** Le drone gr par ce worker. */
    private final Drone drone;

    /** La carte partage entre tous les drones. */
    private final SimulatorMap map;

    /** Verrou partag avec le DisplayWorker pour la synchronisation. */
    private final ReentrantLock displayLock;

    /** Condition pour rveiller le DisplayWorker aprs chaque mouvement. */
    private final Condition displayCondition;

    /** Latch dcrment quand ce drone a termin toutes ses commandes. */
    private final CountDownLatch latch;

    /** Dlai en ms entre deux commandes (pour ralentir la simulation). */
    private static final int STEP_DELAY_MS = 150;

    //  Constructeur 

    /**
     * Cre un thread de travail pour un drone.
     *
     * @param drone            le drone  piloter
     * @param map              la carte partage
     * @param displayLock      verrou partag avec le DisplayWorker
     * @param displayCondition condition pour notifier le DisplayWorker
     * @param latch            latch  dcrmenter  la fin de l'excution
     */
    public DroneWorker(Drone drone, SimulatorMap map,
                       ReentrantLock displayLock, Condition displayCondition,
                       CountDownLatch latch) {
        super("DroneWorker-" + drone.getId());
        this.drone            = drone;
        this.map              = map;
        this.displayLock      = displayLock;
        this.displayCondition = displayCondition;
        this.latch            = latch;
    }

    //  Mthode run 

    /**
     * Excute toutes les commandes du drone, une par une.
     * Aprs chaque commande, notifie le thread d'affichage.
     */
    @Override
    public void run() {
        try {
            for (char cmd : drone.getCommands().toCharArray()) {
                // Vrification de l'interruption entre chaque commande
                if (Thread.currentThread().isInterrupted()) {
                    System.err.println("[" + getName() + "] Interrompu.");
                    break;
                }

                executeStep(cmd);
                notifyDisplay();
                sleep(STEP_DELAY_MS);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[" + getName() + "] Thread interrompu : " + e.getMessage());
        } finally {
            // Toujours dcrmenter le latch pour ne pas bloquer le programme principal
            latch.countDown();
            System.out.println("[" + getName() + "] Drone " + drone.getId()
                    + " a termin. Position finale : " + drone.getPosition());
        }
    }

    //  tapes d'excution 

    /**
     * Excute une commande unique sur le drone de faon thread-safe.
     * Efface la position prcdente, excute la commande, replace le drone.
     *
     * @param cmd la commande  excuter
     */
    private void executeStep(char cmd) {
        // Synchronisation sur la carte pour l'criture (accs concurrent)
        synchronized (map) {
            map.clearDrone(drone);
            drone.executeCommand(cmd, map);
            map.placeDrone(drone);
        }
    }

    /**
     * Notifie le DisplayWorker qu'une mise  jour de la carte est disponible.
     */
    private void notifyDisplay() {
        displayLock.lock();
        try {
            displayCondition.signalAll();
        } finally {
            displayLock.unlock();
        }
    }

    /**
     * Met le thread en pause.
     *
     * @param ms dure en millisecondes
     * @throws InterruptedException si le thread est interrompu pendant la pause
     */
    private void sleep(int ms) throws InterruptedException {
        Thread.sleep(ms);
    }
}
