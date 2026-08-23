package com.smartcare.hospital.controller;

import com.smartcare.hospital.entity.Bill;
import com.smartcare.hospital.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillService service;

    @GetMapping
    public List<Bill> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Bill getById(@PathVariable int id) { return service.getById(id); }

    @PostMapping
    public Bill create(@RequestBody Bill item) { return service.create(item); }

    @PutMapping("/{id}")
    public Bill update(@PathVariable int id, @RequestBody Bill item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }

    @PostMapping("/{id}/pay")
    public String pay(@PathVariable int id) { return service.payBill(id); }
}
