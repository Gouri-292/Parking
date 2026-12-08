package com.example.demo.service;

public interface PaymentStrategy {
    boolean pay(int amountInCents);
}
