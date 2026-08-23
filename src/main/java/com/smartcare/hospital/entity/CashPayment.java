package com.smartcare.hospital.entity;

import java.math.BigDecimal;

public class CashPayment implements PaymentProcessor {
    @Override
    public String processPayment(BigDecimal amount) {
        return "Processed Rs. " + amount + " via Cash at counter.";
    }
}
