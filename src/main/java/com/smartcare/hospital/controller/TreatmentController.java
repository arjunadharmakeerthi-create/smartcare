package com.smartcare.hospital.controller;

import com.smartcare.hospital.entity.Treatment;
import com.smartcare.hospital.service.TreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/treatments")
public class TreatmentController {

    @Autowired
    private TreatmentService service;

    @GetMapping
    public List<Treatment> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Treatment getById(@PathVariable int id) { return service.getById(id); }

    @PostMapping
    public Treatment create(@RequestBody Treatment item) { return service.create(item); }

    @PutMapping("/{id}")
    public Treatment update(@PathVariable int id, @RequestBody Treatment item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }
}
