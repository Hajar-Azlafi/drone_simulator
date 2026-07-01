package com.drone.simulator.network;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Serveur TCP pour la version communicante.
 * coute sur le port 5000 et cre un thread par client connect.
 */
public class DroneServer {

    public static final int PORT = 5000;

    public void start() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     MODE SERVEUR - En attente de connexions");
        System.out.println("=".repeat(50));
        System.out.println("[SERVEUR] Dmarrage sur le port " + PORT + "...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("[SERVEUR] En attente de connexion client...");
            System.out.println("[SERVEUR] (Lancez le client dans un autre terminal)");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("[SERVEUR] Client connect : "
                        + clientSocket.getInetAddress().getHostAddress());
                new Thread(new ServerConnectionHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            if (e.getMessage() != null && e.getMessage().contains("Address already in use")) {
                System.err.println("[ERREUR] Port " + PORT + " dj utilis. Arrtez l'autre instance.");
            } else {
                System.err.println("[ERREUR] Serveur : " + e.getMessage());
            }
        }
    }
}
