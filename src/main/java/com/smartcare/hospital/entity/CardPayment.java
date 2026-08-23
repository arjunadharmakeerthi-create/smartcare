package com.smartcare.hospital.entity;

import java.math.BigDecimal;

public class CardPayment implements PaymentProcessor {
    @Override
    public String processPayment(BigDecimal amount) {
        return "Processed Rs. " + amount + " via Card terminal.";
    }
}
