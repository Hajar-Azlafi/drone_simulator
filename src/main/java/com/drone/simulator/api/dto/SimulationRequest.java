package com.drone.simulator.api.dto;

import java.util.List;

/**
 * DTO pour requete de simulation.
 */
public class SimulationRequest {
    public int mapWidth;
    public int mapHeight;
    public String mode; // "basic", "concurrent", "network"
    public int obstacleDensity; // 0-100
    public List<DroneRequest> drones;

    public SimulationRequest() {}

    public SimulationRequest(int mapWidth, int mapHeight, String mode, int obstacleDensity, List<DroneRequest> drones) {
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
        this.mode = mode;
        this.obstacleDensity = obstacleDensity;
        this.drones = drones;
    }

    @Override
    public String toString() {
        return "SimulationRequest{" +
                "mapWidth=" + mapWidth +
                ", mapHeight=" + mapHeight +
                ", mode='" + mode + '\'' +
                ", obstacleDensity=" + obstacleDensity +
                ", drones=" + drones +
                '}';
    }
}
