package com.drone.simulator.model;

import java.util.List;
import java.util.Random;

/**
 * Reprsentation matricielle de la carte de simulation.
 * Gre les obstacles, le placement des drones et l'affichage.
 *
 * Conventions de la grille :
 *   '.'  = case vide
 *   '#'  = obstacle
 *   '^'  = drone orient Nord
 *   'v'  = drone orient Sud
 *   '>'  = drone orient Est
 *   '<'  = drone orient Ouest
 *
 * Systme de coordonnes :
 *   - x = colonne (0 = gauche)
 *   - y = ligne   (0 = haut)
 */
public class SimulatorMap {

    //  Constantes 

    private static final char OBSTACLE = '#';
    private static final char EMPTY    = '.';

    /** Densit des obstacles gnrs alatoirement (15 % des cases). */
    private static final double OBSTACLE_DENSITY = 0.15;

    //  Attributs 

    private final int width;
    private final int height;

    /**
     * Grille interne : grid[y][x].
     * L'axe Y correspond aux lignes (0 = haut), l'axe X aux colonnes.
     */
    private final char[][] grid;

    //  Constructeur 

    /**
     * Cre une carte vide de la taille spcifie.
     *
     * @param width  largeur de la carte (nombre de colonnes)
     * @param height hauteur de la carte (nombre de lignes)
     */
    public SimulatorMap(int width, int height) {
        this.width  = width;
        this.height = height;
        this.grid   = new char[height][width];

        // Initialisation : toutes les cases sont vides
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[row][col] = EMPTY;
            }
        }
    }

    //  Gestion des obstacles 

    /**
     * Gnre alatoirement des obstacles sur la carte.
     * Les positions initiales des drones fournis en paramtre sont protges :
     * aucun obstacle ne sera plac sur ces positions.
     *
     * @param drones liste des drones dont les positions initiales doivent rester libres
     */
    public void generateObstacles(List<Drone> drones) {
        Random random = new Random();

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                // Placement alatoire selon la densit dfinie
                if (random.nextDouble() < OBSTACLE_DENSITY) {
                    // Vrifier que ce n'est pas une position initiale de drone
                    if (!isDroneInitialPosition(col, row, drones)) {
                        grid[row][col] = OBSTACLE;
                    }
                }
            }
        }
    }

    /**
     * Vrifie si la case (x, y) correspond  la position initiale d'un drone.
     *
     * @param x      coordonne X  vrifier
     * @param y      coordonne Y  vrifier
     * @param drones liste des drones
     * @return true si un drone dmarre  cet emplacement
     */
    private boolean isDroneInitialPosition(int x, int y, List<Drone> drones) {
        for (Drone drone : drones) {
            if (drone.getX() == x && drone.getY() == y) {
                return true;
            }
        }
        return false;
    }

    //  Placement et nettoyage des drones 

    /**
     * Place le symbole d'un drone sur la carte  sa position courante.
     *
     * @param drone le drone  afficher
     */
    public synchronized void placeDrone(Drone drone) {
        int x = drone.getX();
        int y = drone.getY();
        if (isInBounds(x, y)) {
            grid[y][x] = drone.getSymbol();
        }
    }

    /**
     * Efface le symbole d'un drone de la carte (remet la case en vide).
     *  appeler avant de dplacer un drone sur la grille.
     *
     * @param drone le drone  effacer
     */
    public synchronized void clearDrone(Drone drone) {
        int x = drone.getX();
        int y = drone.getY();
        if (isInBounds(x, y) && grid[y][x] != OBSTACLE) {
            grid[y][x] = EMPTY;
        }
    }

    /**
     * Efface tous les drones de la carte (conserve les obstacles).
     * Utile pour le rafrachissement dans la version concurrente.
     *
     * @param drones liste des drones  effacer
     */
    public synchronized void clearDrones(List<Drone> drones) {
        for (Drone drone : drones) {
            clearDrone(drone);
        }
    }

    /**
     * Place tous les drones sur la carte.
     *
     * @param drones liste des drones  afficher
     */
    public synchronized void placeDrones(List<Drone> drones) {
        for (Drone drone : drones) {
            placeDrone(drone);
        }
    }

    //  Tests de position 

    /**
     * Vrifie si une case est occupe par un obstacle.
     *
     * @param x coordonne X
     * @param y coordonne Y
     * @return true si la case contient un obstacle '#'
     */
    public boolean isBlocked(int x, int y) {
        if (!isInBounds(x, y)) {
            return false; // Hors bornes  le wrapping gre ce cas
        }
        return grid[y][x] == OBSTACLE;
    }

    /**
     * Vrifie si les coordonnes sont dans les bornes de la carte.
     *
     * @param x coordonne X
     * @param y coordonne Y
     * @return true si (x, y) est dans la carte
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    //  Wrapping 

    /**
     * Applique le wrapping sur une coordonne pour qu'elle reste dans [0, max[.
     * Utilise le modulo positif pour grer les valeurs ngatives.
     *
     * @param coord valeur  wrapper
     * @param max   taille maximale (excluse)
     * @return valeur wrappe dans [0, max[
     */
    public int wrapCoordinate(int coord, int max) {
        return ((coord % max) + max) % max;
    }

    //  Affichage 

    /**
     * Affiche la carte complte dans la console.
     * Chaque case est spare par un espace pour une meilleure lisibilit.
     */
    public synchronized void display() {
        // Bordure suprieure
        System.out.println(buildBorder());

        for (int row = 0; row < height; row++) {
            StringBuilder line = new StringBuilder("|");
            for (int col = 0; col < width; col++) {
                line.append(grid[row][col]);
                line.append('|');
            }
            System.out.println(line);
        }

        // Bordure infrieure
        System.out.println(buildBorder());
    }

    /**
     * Construit la bordure horizontale de la carte.
     *
     * @return chane de la bordure
     */
    private String buildBorder() {
        return "+" + "-".repeat(width * 2 - 1) + "+";
    }

    //  Getters 

    public int getWidth()  { return width; }
    public int getHeight() { return height; }

    /**
     * Retourne une copie de la grille (pour viter les modifications externes).
     *
     * @return copie de la grille char[][]
     */
    public char[][] getGridCopy() {
        char[][] copy = new char[height][width];
        for (int i = 0; i < height; i++) {
            System.arraycopy(grid[i], 0, copy[i], 0, width);
        }
        return copy;
    }
}
