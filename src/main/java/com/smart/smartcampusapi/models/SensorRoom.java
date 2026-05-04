package com.smart.smartcampusapi.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SensorRoom implements Serializable {
    private String id;
    private String name;
    private String building;
    private int floor;
    private List<String> sensorIds;

    public SensorRoom() {
        this.sensorIds = new ArrayList<>();
    }

    public SensorRoom(String id, String name, String building, int floor) {
        this.id = id;
        this.name = name;
        this.building = building;
        this.floor = floor;
        this.sensorIds = new ArrayList<>();
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getBuilding() { return building; }
    public int getFloor() { return floor; }
    public List<String> getSensorIds() { return sensorIds; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setBuilding(String building) { this.building = building; }
    public void setFloor(int floor) { this.floor = floor; }
    public void setSensorIds(List<String> sensorIds) { this.sensorIds = sensorIds; }
}