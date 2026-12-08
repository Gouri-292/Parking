package com.example.demo.entity;

import jakarta.persistence.Entity;

@Entity
public class Receipt {
    private final String ticketId;
    private final int amountInCents;
    private final Instant exitTime;
    public Receipt(String ticketId, int amountInCents, Instant exitTime) {
        this.ticketId = ticketId; this.amountInCents = amountInCents; this.exitTime = exitTime;
    }
    public int getAmount() { return amountInCents; }
}
