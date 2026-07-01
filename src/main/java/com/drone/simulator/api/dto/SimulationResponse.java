package com.drone.simulator.api.dto;

import java.util.List;

/**
 * DTO pour reponse de simulation.
 * Contient les positions finales des drones et les logs.
 */
public class SimulationResponse {
    public boolean success;
    public List<DroneFrame> frames;
    public List<String> logs;
    public String error;

    public SimulationResponse() {}

    public SimulationResponse(boolean success, List<DroneFrame> frames, List<String> logs) {
        this.success = success;
        this.frames = frames;
        this.logs = logs;
        this.error = null;
    }

    public SimulationResponse(boolean success, String error) {
        this.success = success;
        this.error = error;
        this.frames = List.of();
        this.logs = List.of();
    }

    /**
     * Representation d'une frame d'animation.
     */
    public static class DroneFrame {
        public int tick;
        public List<DroneRequest> drones;
        public Integer activeDroneId;

        public DroneFrame() {}

        public DroneFrame(int tick, List<DroneRequest> drones, Integer activeDroneId) {
            this.tick = tick;
            this.drones = drones;
            this.activeDroneId = activeDroneId;
        }
    }

    @Override
    public String toString() {
        return "SimulationResponse{" +
                "success=" + success +
                ", frames=" + (frames != null ? frames.size() : 0) +
                ", logs=" + (logs != null ? logs.size() : 0) +
                ", error='" + error + '\'' +
                '}';
    }
}
