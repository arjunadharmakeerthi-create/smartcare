package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.Department;
import com.smartcare.hospital.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    private void validateDepartment(Department department) {
        if (department.getDepName() == null || department.getDepName().trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }
        if (department.getLocation() == null || department.getLocation().trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty");
        }
    }

    public List<Department> getAll() { return repository.findAll(); }

    public Department getById(int id) { return repository.findById(id).orElse(null); }

    public Department create(Department item) {
        validateDepartment(item);
        return repository.save(item);
    }

    public Department update(int id, Department updatedItem) {
        Department existing = repository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Department not found with ID: " + id);
        }
        existing.setDepName(updatedItem.getDepName());
        existing.setLocation(updatedItem.getLocation());
        existing.setHeadDoctorId(updatedItem.getHeadDoctorId());
        validateDepartment(existing);
        return repository.save(existing);
    }

    public void delete(int id) { repository.deleteById(id); }
}
