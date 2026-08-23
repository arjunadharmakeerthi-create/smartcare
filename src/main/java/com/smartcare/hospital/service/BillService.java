package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.*;
import com.smartcare.hospital.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository repository;

    private void validateBill(Bill bill) {
        if (bill.getTotalAmount() == null || bill.getTotalAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Total amount must be greater than zero");
        }
    }

    public List<Bill> getAll() { return repository.findAll(); }

    public Bill getById(int id) { return repository.findById(id).orElse(null); }

    public Bill create(Bill item) {
        validateBill(item);
        return repository.save(item);
    }

    public Bill update(int id, Bill updatedItem) {
        Bill existing = repository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Bill not found with ID: " + id);
        }
        existing.setBillDate(updatedItem.getBillDate());
        existing.setTotalAmount(updatedItem.getTotalAmount());
        existing.setPaymentStatus(updatedItem.getPaymentStatus());
        existing.setPaymentMethod(updatedItem.getPaymentMethod());
        existing.setPatientId(updatedItem.getPatientId());
        validateBill(existing);
        return repository.save(existing);
    }

    public void delete(int id) { repository.deleteById(id); }

    // --- Polymorphism demonstration ---
    // Same method call (processor.processPayment(...)), different actual
    // behavior depending on which class is plugged in at runtime.
    public String payBill(int id) {
        Bill bill = repository.findById(id).orElse(null);
        if (bill == null) {
            throw new IllegalArgumentException("Bill not found with ID: " + id);
        }

        PaymentProcessor processor;
        switch (bill.getPaymentMethod()) {
            case Cash -> processor = new CashPayment();
            case Card -> processor = new CardPayment();
            case Online -> processor = new OnlinePayment();
            default -> throw new IllegalArgumentException("Unknown payment method");
        }

        String result = processor.processPayment(bill.getTotalAmount());
        bill.setPaymentStatus(Bill.PaymentStatus.Paid);
        repository.save(bill);
        return result;
    }
}
