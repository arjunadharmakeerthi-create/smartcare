package com.smartcare.hospital.entity;

import java.math.BigDecimal;

public class OnlinePayment implements PaymentProcessor {
    @Override
    public String processPayment(BigDecimal amount) {
        return "Processed Rs. " + amount + " via Online gateway.";
    }
}