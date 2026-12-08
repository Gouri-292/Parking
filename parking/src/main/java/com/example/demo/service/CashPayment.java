package com.example.demo.service;

public class CashPayment implements PaymentStrategy{
    @Override
    public boolean pay(int amountInCents) {
        return true;
    }
}
