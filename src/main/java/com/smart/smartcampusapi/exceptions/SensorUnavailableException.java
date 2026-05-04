package com.smart.smartcampusapi.exceptions;

public class SensorUnavailableException extends RuntimeException {
    private final String sensorId;

    public SensorUnavailableException(String sensorId) {
        super("Sensor " + sensorId + " is currently in MAINTENANCE mode");
        this.sensorId = sensorId;
    }

    public String getSensorId() { return sensorId; }
}