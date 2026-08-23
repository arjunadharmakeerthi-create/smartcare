package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.LabTest;
import com.smartcare.hospital.repository.LabTestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LabTestService {

    @Autowired
    private LabTestRepository repository;

    private void validateLabTest(LabTest test) {
        if (test.getTestName() == null || test.getTestName().trim().isEmpty()) {
            throw new IllegalArgumentException("Test name cannot be empty");
        }
        if (test.getTestDate() == null) {
            throw new IllegalArgumentException("Test date cannot be empty");
        }

        if (test.getTestStatus() == LabTest.TestStatus.Completed &&
                (test.getTestResult() == null || test.getTestResult().trim().isEmpty())) {
            throw new IllegalArgumentException("A completed test must have a result");
        }
    }

    public List<LabTest> getAll() { return repository.findAll(); }

    public LabTest getById(int id) { return repository.findById(id).orElse(null); }

    public LabTest create(LabTest item) {
        validateLabTest(item);
        return repository.save(item);
    }

    public LabTest update(int id, LabTest updatedItem) {
        LabTest existing = repository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Lab test not found with ID: " + id);
        }
        existing.setTestName(updatedItem.getTestName());
        existing.setTestDate(updatedItem.getTestDate());
        existing.setTestResult(updatedItem.getTestResult());
        existing.setTechnicianName(updatedItem.getTechnicianName());
        existing.setTestStatus(updatedItem.getTestStatus());
        existing.setPatientId(updatedItem.getPatientId());
        existing.setDoctorId(updatedItem.getDoctorId());
        validateLabTest(existing);
        return repository.save(existing);
    }

    public void delete(int id) { repository.deleteById(id); }
}
