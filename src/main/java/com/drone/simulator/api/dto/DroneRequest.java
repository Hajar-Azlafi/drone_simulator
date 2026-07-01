package com.drone.simulator.api.dto;

/**
 * DTO pour representation d'un drone en requete/reponse.
 */
public class DroneRequest {
    public int id;
    public int x;
    public int y;
    public char orientation;
    public String commands;

    public DroneRequest() {}

    public DroneRequest(int id, int x, int y, char orientation, String commands) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.orientation = orientation;
        this.commands = commands;
    }

    @Override
    public String toString() {
        return "DroneRequest{" +
                "id=" + id +
                ", x=" + x +
                ", y=" + y +
                ", orientation=" + orientation +
                ", commands='" + commands + '\'' +
                '}';
    }
}
