package com.smartcare.hospital.entity;

import java.math.BigDecimal;

public interface PaymentProcessor {
    String processPayment(BigDecimal amount);
}
