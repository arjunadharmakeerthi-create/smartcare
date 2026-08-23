package com.smartcare.hospital.controller;

import com.smartcare.hospital.entity.LabTest;
import com.smartcare.hospital.service.LabTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/labtests")
public class LabTestController {

    @Autowired
    private LabTestService service;

    @GetMapping
    public List<LabTest> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public LabTest getById(@PathVariable int id) { return service.getById(id); }

    @PostMapping
    public LabTest create(@RequestBody LabTest item) { return service.create(item); }

    @PutMapping("/{id}")
    public LabTest update(@PathVariable int id, @RequestBody LabTest item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }
}
