package com.paymentgateway.mastercard.repository;

import com.paymentgateway.mastercard.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByCardNumberAndExpiryAndCvv(String cardNumber, String expiry, String cvv);
}
