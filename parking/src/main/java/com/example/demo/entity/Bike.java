package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Bike extends Vehicle{


    public Bike(String plate) {
        super(plate, VehicleType.BIKE);
    }

    public Bike() {

    }
}
