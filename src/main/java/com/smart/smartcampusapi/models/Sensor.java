package com.smart.smartcampusapi.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Sensor implements Serializable {
    private String id;
    private String type;
    private String roomId;
    private String status;
    private String currentValue;
    private List<SensorReading> readings;

    public Sensor() {
        this.readings = new ArrayList<>();
        this.status = "ACTIVE";
        this.currentValue = "N/A";
    }

    public Sensor(String id, String type, String roomId) {
        this.id = id;
        this.type = type;
        this.roomId = roomId;
        this.readings = new ArrayList<>();
        this.status = "ACTIVE";
        this.currentValue = "N/A";
    }

    // Getters
    public String getId() { return id; }
    public String getType() { return type; }
    public String getRoomId() { return roomId; }
    public String getStatus() { return status; }
    public String getCurrentValue() { return currentValue; }
    public List<SensorReading> getReadings() { return readings; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setType(String type) { this.type = type; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public void setStatus(String status) { this.status = status; }
    public void setCurrentValue(String currentValue) { this.currentValue = currentValue; }
    public void setReadings(List<SensorReading> readings) { this.readings = readings; }
}