package com.drone.simulator.api.controller;

import com.drone.simulator.api.dto.SimulationRequest;
import com.drone.simulator.api.dto.SimulationResponse;
import com.drone.simulator.api.service.SimulationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller pour l'API Drone Simulator.
 * Endpoints:
 *   POST /api/simulate - lance une simulation
 */
@RestController
@RequestMapping("/api")
public class SimulatorController {

    @Autowired
    private SimulationService simulationService;

    /**
     * Endpoint principal: lancer une simulation.
     * Prend une requete JSON avec carte, drones, mode, et retourne les frames.
     */
    @PostMapping(value = "/simulate",
                 consumes = MediaType.APPLICATION_JSON_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SimulationResponse> simulate(@RequestBody SimulationRequest request) {
        System.out.println("[API] Simulation request received: " + request);
        SimulationResponse response = simulationService.simulate(request);
        System.out.println("[API] Response: " + response);
        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint.
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("{\"status\":\"ok\"}");
    }
}
