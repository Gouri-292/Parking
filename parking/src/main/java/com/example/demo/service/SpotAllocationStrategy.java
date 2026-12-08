package com.example.demo.service;

import com.example.demo.entity.ParkingSpot;
import com.example.demo.entity.Vehicle;

import java.util.List;

public interface SpotAllocationStrategy {
    ParkingSpot findAndClaim(List<ParkingFloor> floors, Vehicle vehicle);
}
