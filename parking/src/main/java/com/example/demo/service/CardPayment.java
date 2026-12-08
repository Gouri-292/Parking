package com.example.demo.service;

public class CardPayment implements PaymentStrategy{
    private final String cardToken;

    public CardPayment(String cardToken) {
        this.cardToken = cardToken;
    }
    @Override
    public boolean pay(int amountInCents) {
        return CardGateway.charge(cardToken, amountInCents);
    }
}
