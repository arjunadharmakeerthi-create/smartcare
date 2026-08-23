package com.smartcare.hospital.controller;

import com.smartcare.hospital.entity.Admission;
import com.smartcare.hospital.service.AdmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admissions")
public class AdmissionController {

    @Autowired
    private AdmissionService service;

    @GetMapping
    public List<Admission> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Admission getById(@PathVariable int id) { return service.getById(id); }

    @PostMapping
    public Admission create(@RequestBody Admission item) { return service.create(item); }

    @PutMapping("/{id}")
    public Admission update(@PathVariable int id, @RequestBody Admission item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }
}