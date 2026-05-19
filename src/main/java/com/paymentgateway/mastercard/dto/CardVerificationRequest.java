package com.paymentgateway.mastercard.dto;

public record CardVerificationRequest(
        String cardNumber,
        String expiry,
        String cvv
) {}
