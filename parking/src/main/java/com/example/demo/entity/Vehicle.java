package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
abstract class Vehicle {
    @Id
    private String plateNumber;
    private VehicleType type;

    public Vehicle(){}

    protected Vehicle(String plateNumber, VehicleType type) {
        this.plateNumber = plateNumber;
        this.type = type;
    }
    public String getPlate() { return plateNumber; }
    public VehicleType getType() { return type; }
}
