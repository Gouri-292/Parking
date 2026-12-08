package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.Instant;

@Entity
public class Ticket {
    @Id
    private final String ticketId;
    private final String plateNumber;
    private final VehicleType vehicleType;
    private final String spotId;
    private final Instant entryTime;

    public Ticket(){

    }

    public Ticket(String ticketId, Vehicle v, ParkingSpot spot, Instant entryTime) {
        this.ticketId = ticketId;
        this.plateNumber = v.getPlate();
        this.vehicleType = v.getType();
        this.spotId = spot.getId();
        this.entryTime = entryTime;
    }
    public String getId() {
        return ticketId;
    }
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    public String getSpotId() {
        return spotId;
    }
    public Instant getEntryTime() {
        return entryTime;
    }
}
