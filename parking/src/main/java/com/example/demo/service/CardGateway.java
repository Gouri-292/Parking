package com.example.demo.service;

public class CardGateway {
    static boolean charge(String cardToken, int amountInCents) {
        return cardToken != null && amountInCents > 0;
    }
}
