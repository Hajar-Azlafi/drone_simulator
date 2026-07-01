package com.drone.simulator.utils;

import com.drone.simulator.model.Drone;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lecture du fichier de configuration des drones.
 *
 * Format accepte (2 variantes) :
 *   Variante A (avec compte de drones) :
 *     20 20
 *     2
 *     0 5 N LMLMLMLMM
 *     5 0 S MMRMMRMRRM
 *
 *   Variante B (sans compte) :
 *     20 20
 *     0 5 N LMLMLMLMM
 *     5 0 S MMRMMRMRRM
 */
public class FileConfigReader {

    private int mapWidth;
    private int mapHeight;
    private final List<Drone> drones = new ArrayList<>();

    // ------------------------------------------------------------------ //

    public void readConfiguration(String filename) throws IOException {
        if (!Files.exists(Path.of(filename))) {
            throw new IOException("Fichier introuvable : " + filename);
        }

        drones.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            // Line 1 : map dimensions
            String firstLine = reader.readLine();
            if (firstLine == null || firstLine.isBlank()) {
                throw new IllegalArgumentException("Fichier vide ou premiere ligne manquante.");
            }
            parseMapDimensions(firstLine.trim());

            // Line 2 onwards: optional drone-count line, then drone data
            int droneId = 0;
            String line;
            boolean foundDroneCountLine = false;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");

                // Pure integer => drone count line (skip it)
                if (!foundDroneCountLine && parts.length == 1) {
                    try {
                        Integer.parseInt(parts[0]);
                        foundDroneCountLine = true;
                        continue;
                    } catch (NumberFormatException ignored) { /* fall through */ }
                }

                // Otherwise treat as drone line
                drones.add(parseDroneData(droneId++, line));
            }
        }

        if (drones.isEmpty()) {
            throw new IllegalArgumentException("Aucun drone trouve dans le fichier.");
        }

        System.out.println("[CONFIG] Carte " + mapWidth + "x" + mapHeight
                + " | " + drones.size() + " drone(s) depuis : " + filename);
    }

    // ------------------------------------------------------------------ //

    private void parseMapDimensions(String line) {
        String[] parts = line.split("\\s+");
        if (parts.length < 2) {
            throw new IllegalArgumentException(
                    "Dimensions invalides. Attendu 'largeur hauteur'. Recu : '" + line + "'");
        }
        try {
            mapWidth  = Integer.parseInt(parts[0]);
            mapHeight = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Dimensions non numeriques : '" + line + "'", e);
        }
        if (mapWidth <= 0 || mapHeight <= 0) {
            throw new IllegalArgumentException(
                    "Dimensions doivent etre positives. Recu : " + mapWidth + "x" + mapHeight);
        }
    }

    private Drone parseDroneData(int id, String line) {
        String[] parts = line.split("\\s+");
        if (parts.length < 4) {
            throw new IllegalArgumentException(
                    "Format invalide drone " + id + ". Attendu 'x y orientation commandes'. Recu : '" + line + "'");
        }
        int x, y;
        try {
            x = Integer.parseInt(parts[0]);
            y = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Coordonnees non numeriques drone " + id + " : '" + line + "'", e);
        }
        char orientation = parts[2].toUpperCase().charAt(0);
        if (!"NSEW".contains(String.valueOf(orientation))) {
            throw new IllegalArgumentException(
                    "Orientation invalide drone " + id + " : '" + orientation + "'");
        }
        if (x < 0 || x >= mapWidth || y < 0 || y >= mapHeight) {
            throw new IllegalArgumentException(
                    "Coordonnees hors carte drone " + id + " : (" + x + "," + y + ")");
        }
        String commands = parts[3].toUpperCase();
        for (char cmd : commands.toCharArray()) {
            if (!"LRMB".contains(String.valueOf(cmd))) {
                throw new IllegalArgumentException(
                        "Commande invalide '" + cmd + "' pour drone " + id);
            }
        }
        return new Drone(id, x, y, orientation, commands);
    }

    // ------------------------------------------------------------------ //

    /** Charge la configuration depuis une liste de lignes (version reseau). */
    public void readFromLines(List<String> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("Aucune donnee recue.");
        }
        drones.clear();

        parseMapDimensions(lines.get(0).trim());

        boolean skippedCount = false;
        int droneId = 0;
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s+");
            if (!skippedCount && parts.length == 1) {
                try { Integer.parseInt(parts[0]); skippedCount = true; continue; }
                catch (NumberFormatException ignored) {}
            }
            drones.add(parseDroneData(droneId++, line));
        }

        if (drones.isEmpty()) {
            throw new IllegalArgumentException("Aucun drone dans les donnees recues.");
        }
    }

    // ------------------------------------------------------------------ //

    public int getMapWidth()       { return mapWidth; }
    public int getMapHeight()      { return mapHeight; }
    public List<Drone> getDrones() { return new ArrayList<>(drones); }
}
