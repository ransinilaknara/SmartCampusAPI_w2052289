package com.smart.smartcampusapi.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public class SensorReading implements Serializable {
    private String id;
    private String value;
    private LocalDateTime timestamp;

    public SensorReading() {}

    public SensorReading(String value) {
        this.id = UUID.randomUUID().toString();
        this.value = value;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public String getId() { return id; }
    public String getValue() { return value; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setValue(String value) { this.value = value; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}