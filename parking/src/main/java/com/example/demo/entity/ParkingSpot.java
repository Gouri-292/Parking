package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.concurrent.atomic.AtomicBoolean;

@Entity
public class ParkingSpot {
    @Id

    private final String spotId;
    private final SpotType type;
    private final AtomicBoolean occupied = new AtomicBoolean(false);
    private volatile Vehicle vehicle;

    public ParkingSpot(String spotId, SpotType type) {
        this.spotId = spotId;
        this.type = type;
    }
    public String getId() {
        return spotId;
    }

    public SpotType getType() {
        return type;
    }

    public boolean tryOccupy(Vehicle v) {          // atomic claim
        if (occupied.compareAndSet(false, true)) {
            this.vehicle = v;
            return true;
        }
        return false;
    }
    public void vacate() {
        this.vehicle = null;
        occupied.set(false);
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "spotId='" + spotId + '\'' +
                '}';
    }
}
