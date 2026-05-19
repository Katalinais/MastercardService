package com.paymentgateway.mastercard.service;

import com.paymentgateway.mastercard.repository.CardRepository;
import org.springframework.stereotype.Service;

@Service
public class CardService {

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public boolean cardExists(String cardNumber, String expiry, String cvv) {
        return cardRepository.findByCardNumberAndExpiryAndCvv(cardNumber, expiry, cvv).isPresent();
    }
}
