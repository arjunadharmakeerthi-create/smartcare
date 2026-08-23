package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.Admission;
import com.smartcare.hospital.repository.AdmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdmissionService {

    @Autowired
    private AdmissionRepository repository;

    private void validateAdmission(Admission admission) {
        if (admission.getAdmissionDate() == null) {
            throw new IllegalArgumentException("Admission date cannot be empty");
        }
        if (admission.getBedNumber() == null || admission.getBedNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Bed number cannot be empty");
        }
        if (admission.getDischargeDate() != null &&
                admission.getDischargeDate().isBefore(admission.getAdmissionDate())) {
            throw new IllegalArgumentException("Discharge date cannot be before admission date");
        }
    }

    public List<Admission> getAll() { return repository.findAll(); }

    public Admission getById(int id) { return repository.findById(id).orElse(null); }

    public Admission create(Admission item) {
        validateAdmission(item);
        return repository.save(item);
    }

    public Admission update(int id, Admission updatedItem) {
        Admission existing = repository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Admission not found with ID: " + id);
        }
        existing.setAdmissionDate(updatedItem.getAdmissionDate());
        existing.setDischargeDate(updatedItem.getDischargeDate());
        existing.setBedNumber(updatedItem.getBedNumber());
        existing.setAdmissionStatus(updatedItem.getAdmissionStatus());
        existing.setRoomId(updatedItem.getRoomId());
        existing.setPatientId(updatedItem.getPatientId());
        existing.setDoctorId(updatedItem.getDoctorId());
        validateAdmission(existing);
        return repository.save(existing);
    }

    public void delete(int id) { repository.deleteById(id); }
}
