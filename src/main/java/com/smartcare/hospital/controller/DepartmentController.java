package com.smartcare.hospital.controller;

import com.smartcare.hospital.entity.Department;
import com.smartcare.hospital.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @GetMapping
    public List<Department> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Department getById(@PathVariable int id) { return service.getById(id); }

    @PostMapping
    public Department create(@RequestBody Department item) { return service.create(item); }

    @PutMapping("/{id}")
    public Department update(@PathVariable int id, @RequestBody Department item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }
}
