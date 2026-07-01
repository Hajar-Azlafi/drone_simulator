package com.drone.simulator.api.service;

import com.drone.simulator.api.dto.DroneRequest;
import com.drone.simulator.api.dto.SimulationRequest;
import com.drone.simulator.api.dto.SimulationResponse;
import com.drone.simulator.model.Drone;
import com.drone.simulator.model.SimulatorMap;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service pour orchestrer les simulations et fournir les frames d'animation.
 * Utilise le code existant (BasicSimulator, ConcurrentSimulator, etc.)
 */
@Service
public class SimulationService {

    public SimulationResponse simulate(SimulationRequest request) {
        try {
            // Valider la requete
            if (request.mapWidth <= 0 || request.mapHeight <= 0) {
                return new SimulationResponse(false, "Dimensions invalides");
            }
            if (request.drones == null || request.drones.isEmpty()) {
                return new SimulationResponse(false, "Aucun drone specifie");
            }

            // Convertir les DTOs en objets domaine
            List<Drone> drones = new ArrayList<>();
            for (int i = 0; i < request.drones.size(); i++) {
                DroneRequest dto = request.drones.get(i);
                drones.add(new Drone(i, dto.x, dto.y, dto.orientation, dto.commands));
            }

            // Initialiser la carte
            SimulatorMap map = new SimulatorMap(request.mapWidth, request.mapHeight);
            map.generateObstacles(drones);

            // Executer la simulation et collecter les frames
            List<SimulationResponse.DroneFrame> frames = new ArrayList<>();
            List<String> logs = new ArrayList<>();

            if ("concurrent".equalsIgnoreCase(request.mode)) {
                simulateConcurrent(drones, map, frames, logs);
            } else {
                simulateBasic(drones, map, frames, logs);
            }

            logs.add("Simulation terminee avec succes.");
            return new SimulationResponse(true, frames, logs);

        } catch (Exception e) {
            return new SimulationResponse(false, "Erreur: " + e.getMessage());
        }
    }

    private void simulateBasic(List<Drone> drones, SimulatorMap map,
                               List<SimulationResponse.DroneFrame> frames,
                               List<String> logs) {
        logs.add("Mode: Basique (sequentiel)");
        map.placeDrones(drones);
        frames.add(new SimulationResponse.DroneFrame(0, cloneDroneList(drones), null));

        int tick = 1;
        for (Drone drone : drones) {
            logs.add("Drone " + drone.getId() + " commence en " + drone.getPosition());
            for (char cmd : drone.getCommands().toCharArray()) {
                map.clearDrone(drone);
                drone.executeCommand(cmd, map);
                map.placeDrone(drone);
                frames.add(new SimulationResponse.DroneFrame(tick++, cloneDroneList(drones), drone.getId()));
                try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
            logs.add("Drone " + drone.getId() + " termine en " + drone.getPosition());
            map.clearDrone(drone);
        }
    }

    private void simulateConcurrent(List<Drone> drones, SimulatorMap map,
                                    List<SimulationResponse.DroneFrame> frames,
                                    List<String> logs) {
        logs.add("Mode: Concurrent (multidrone)");
        map.placeDrones(drones);
        frames.add(new SimulationResponse.DroneFrame(0, cloneDroneList(drones), null));

        int maxSteps = drones.stream().mapToInt(d -> d.getCommands().length()).max().orElse(0);
        int tick = 1;

        for (int step = 0; step < maxSteps; step++) {
            for (Drone drone : drones) {
                if (step >= drone.getCommands().length()) continue;
                map.clearDrone(drone);
                char cmd = drone.getCommands().charAt(step);
                drone.executeCommand(cmd, map);
                map.placeDrone(drone);
                frames.add(new SimulationResponse.DroneFrame(tick++, cloneDroneList(drones), drone.getId()));
                try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        }

        drones.forEach(d -> logs.add("Drone " + d.getId() + " final: " + d.getPosition()));
    }

    private List<DroneRequest> cloneDroneList(List<Drone> drones) {
        return drones.stream()
                .map(d -> new DroneRequest(d.getId(), d.getX(), d.getY(), d.getOrientation(), d.getCommands()))
                .collect(Collectors.toList());
    }
}
