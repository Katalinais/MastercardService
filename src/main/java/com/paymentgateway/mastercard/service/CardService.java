package com.paymentgateway.mastercard.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CardService {

    private record CardData(String expiry, String cvv) {}

    // cardNumber -> { expiry, cvv }
    private static final Map<String, CardData> CARDS = Map.of(
            "5412345678901234", new CardData("12/28", "123"),
            "5500005555555559", new CardData("08/27", "456"),
            "5105105105105100", new CardData("03/26", "789")
    );

    public boolean cardExists(String cardNumber, String expiry, String cvv) {
        CardData card = CARDS.get(cardNumber);
        return card != null && card.expiry().equals(expiry) && card.cvv().equals(cvv);
    }
}
