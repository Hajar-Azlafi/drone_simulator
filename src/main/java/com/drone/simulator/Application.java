package com.drone.simulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application Spring Boot pour Drone Simulator.
 * API REST sur http://localhost:8080
 * React UI sur http://localhost:5174 (mode dev Vite)
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
