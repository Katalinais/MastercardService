package com.paymentgateway.mastercard.controller;

import com.paymentgateway.mastercard.dto.CardVerificationRequest;
import com.paymentgateway.mastercard.service.CardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/card")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping("/verify")
    public ResponseEntity<Map<String, Object>> verifyCard(@RequestBody CardVerificationRequest request) {
        boolean exists = cardService.cardExists(request.cardNumber(), request.expiry(), request.cvv());
        return ResponseEntity.ok(Map.of(
                "cardNumber", request.cardNumber(),
                "exists", exists
        ));
    }
}
