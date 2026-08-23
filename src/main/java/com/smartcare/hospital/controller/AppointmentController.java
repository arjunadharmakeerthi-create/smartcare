package com.smartcare.hospital.controller;

import com.smartcare.hospital.entity.Appointment;
import com.smartcare.hospital.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @GetMapping
    public List<Appointment> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Appointment getById(@PathVariable int id) { return service.getById(id); }

    @PostMapping
    public Appointment create(@RequestBody Appointment item) { return service.create(item); }

    @PutMapping("/{id}")
    public Appointment update(@PathVariable int id, @RequestBody Appointment item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }
}