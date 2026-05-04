package com.smart.smartcampusapi.service;

import com.smart.smartcampusapi.models.SensorRoom;
import com.smart.smartcampusapi.models.Sensor;
import com.smart.smartcampusapi.models.SensorReading;
import java.util.concurrent.ConcurrentHashMap;

public class DataStore {
    private static DataStore instance;
    private final ConcurrentHashMap<String, SensorRoom> rooms;
    private final ConcurrentHashMap<String, Sensor> sensors;

    private DataStore() {
        rooms = new ConcurrentHashMap<>();
        sensors = new ConcurrentHashMap<>();
        initializeSampleData();
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    private void initializeSampleData() {
        // Sample Rooms
        SensorRoom room1 = new SensorRoom("R001", "Lecture Hall A", "Main Building", 2);
        SensorRoom room2 = new SensorRoom("R002", "Computer Lab 203", "Science Block", 1);
        SensorRoom room3 = new SensorRoom("R003", "Meeting Room 101", "Administration", 1);

        rooms.put("R001", room1);
        rooms.put("R002", room2);
        rooms.put("R003", room3);

        // Sample Sensors
        Sensor sensor1 = new Sensor("S001", "CO2", "R001");
        Sensor sensor2 = new Sensor("S002", "OCCUPANCY", "R001");
        Sensor sensor3 = new Sensor("S003", "LIGHTING", "R002");

        // Add sample readings
        sensor1.getReadings().add(new SensorReading("450 ppm"));
        sensor1.getReadings().add(new SensorReading("520 ppm"));
        sensor1.setCurrentValue("520 ppm");

        sensor2.setCurrentValue("12 people");
        sensor3.setCurrentValue("75% brightness");

        sensors.put("S001", sensor1);
        sensors.put("S002", sensor2);
        sensors.put("S003", sensor3);

        room1.getSensorIds().add("S001");
        room1.getSensorIds().add("S002");
        room2.getSensorIds().add("S003");
    }

    public ConcurrentHashMap<String, SensorRoom> getRooms() {
        return rooms;
    }

    public ConcurrentHashMap<String, Sensor> getSensors() {
        return sensors;
    }
}