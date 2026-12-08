package com.example.demo.entity;

public enum SpotType {
    SMALL,COMPACT,LARGE;

    public static SpotType[] compatible(VehicleType v) {
        switch (v) {
            case BIKE:  return new SpotType[]{ SMALL, COMPACT, LARGE };
            case CAR:   return new SpotType[]{ COMPACT, LARGE };
            case TRUCK: return new SpotType[]{ LARGE };
            default:    throw new IllegalArgumentException("unknown type " + v);
        }
    }
}
