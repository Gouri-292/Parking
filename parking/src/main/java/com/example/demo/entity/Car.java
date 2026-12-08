package com.example.demo.entity;

import jakarta.persistence.Entity;

@Entity
public class Car extends Vehicle{
    public Car(String plate) {
        super(plate, VehicleType.CAR);
    }

    public Car() {

    }
}
