package com.drone.simulator.model;

/**
 * Classe mtier reprsentant un drone sur la carte.
 * Gre la position, l'orientation et l'excution des commandes.
 *
 * Orientations possibles : N (Nord), S (Sud), E (Est), W (Ouest)
 * Commandes possibles   : L (gauche), R (droite), M (avancer), B (reculer)
 */
public class Drone {

    //  Attributs 

    /** Coordonne X (colonne) du drone sur la carte. */
    private int x;

    /** Coordonne Y (ligne) du drone sur la carte. */
    private int y;

    /** Orientation courante du drone : N, S, E, W. */
    private char orientation;

    /** Chane de commandes  excuter (ex: "LMLMLMLMM"). */
    private String commands;

    /** Identifiant unique du drone (pour l'affichage). */
    private final int id;

    // Squences de rotation pour simplifier les virages
    private static final char[] ROTATION = {'N', 'E', 'S', 'W'};

    //  Constructeur 

    /**
     * Construit un drone avec sa position initiale, son orientation et ses commandes.
     *
     * @param id          identifiant unique du drone
     * @param x           coordonne X initiale
     * @param y           coordonne Y initiale
     * @param orientation orientation initiale (N, S, E, W)
     * @param commands    chane de commandes  excuter
     */
    public Drone(int id, int x, int y, char orientation, String commands) {
        this.id          = id;
        this.x           = x;
        this.y           = y;
        this.orientation = orientation;
        this.commands    = commands;
    }

    //  Mthodes de rotation 

    /**
     * Tourne le drone de 90 vers la gauche sans changer de position.
     * N  W  S  E  N
     */
    public void turnLeft() {
        int index = getOrientationIndex();
        // Modulo positif pour viter les indices ngatifs
        orientation = ROTATION[(index + 3) % 4];
    }

    /**
     * Tourne le drone de 90 vers la droite sans changer de position.
     * N  E  S  W  N
     */
    public void turnRight() {
        int index = getOrientationIndex();
        orientation = ROTATION[(index + 1) % 4];
    }

    /**
     * Retourne l'indice de l'orientation courante dans le tableau ROTATION.
     *
     * @return indice dans {0=N, 1=E, 2=S, 3=W}
     */
    private int getOrientationIndex() {
        for (int i = 0; i < ROTATION.length; i++) {
            if (ROTATION[i] == orientation) {
                return i;
            }
        }
        return 0; // Ne devrait jamais arriver si les donnes sont valides
    }

    //  Mthodes de dplacement 

    /**
     * Avance le drone d'une case dans la direction de son orientation.
     * Si la case cible est un obstacle, le drone reste sur place.
     * Si le drone sort de la carte, le wrapping est appliqu.
     *
     * @param map la carte de simulation
     */
    public void moveForward(SimulatorMap map) {
        int[] next = computeNextPosition(1, map);
        if (!map.isBlocked(next[0], next[1])) {
            x = next[0];
            y = next[1];
        }
    }

    /**
     * Recule le drone d'une case dans la direction oppose  son orientation.
     * Si la case cible est un obstacle, le drone reste sur place.
     * Si le drone sort de la carte, le wrapping est appliqu.
     *
     * @param map la carte de simulation
     */
    public void moveBackward(SimulatorMap map) {
        int[] next = computeNextPosition(-1, map);
        if (!map.isBlocked(next[0], next[1])) {
            x = next[0];
            y = next[1];
        }
    }

    /**
     * Calcule la prochaine position selon l'orientation et le sens du dplacement.
     *
     * @param direction +1 pour avancer, -1 pour reculer
     * @param map       la carte (pour le wrapping)
     * @return tableau [newX, newY] aprs wrapping
     */
    private int[] computeNextPosition(int direction, SimulatorMap map) {
        int newX = x;
        int newY = y;

        switch (orientation) {
            case 'N' -> newY -= direction; // Nord = Y dcrot (ligne vers le haut)
            case 'S' -> newY += direction; // Sud  = Y crot
            case 'E' -> newX += direction; // Est  = X crot
            case 'W' -> newX -= direction; // Ouest= X dcrot
        }

        // Application du wrapping (modulo positif)
        newX = map.wrapCoordinate(newX, map.getWidth());
        newY = map.wrapCoordinate(newY, map.getHeight());

        return new int[]{newX, newY};
    }

    //  Excution d'une commande 

    /**
     * Excute une commande unique sur le drone.
     *
     * @param cmd la commande  excuter : L, R, M, B
     * @param map la carte de simulation
     */
    public void executeCommand(char cmd, SimulatorMap map) {
        switch (cmd) {
            case 'L' -> turnLeft();
            case 'R' -> turnRight();
            case 'M' -> moveForward(map);
            case 'B' -> moveBackward(map);
            default  -> System.err.println("[WARN] Commande inconnue ignore : " + cmd);
        }
    }

    //  Informations 

    /**
     * Retourne la position formate du drone : "x y orientation".
     *
     * @return chane de position (ex: "1 3 S")
     */
    public String getPosition() {
        return x + " " + y + " " + orientation;
    }

    /**
     * Retourne le symbole d'affichage du drone selon son orientation.
     *
     * @return caractre d'affichage : ^, v, >, <
     */
    public char getSymbol() {
        return switch (orientation) {
            case 'N' -> '^';
            case 'S' -> 'v';
            case 'E' -> '>';
            case 'W' -> '<';
            default  -> '?';
        };
    }

    //  Getters / Setters 

    public int getId()           { return id; }
    public int getX()            { return x; }
    public int getY()            { return y; }
    public char getOrientation() { return orientation; }
    public String getCommands()  { return commands; }

    public void setX(int x)                       { this.x = x; }
    public void setY(int y)                       { this.y = y; }
    public void setOrientation(char orientation)  { this.orientation = orientation; }

    @Override
    public String toString() {
        return "Drone " + id + " [" + getPosition() + "] commandes=" + commands;
    }
}
