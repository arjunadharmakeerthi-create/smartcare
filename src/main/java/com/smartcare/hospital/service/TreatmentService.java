package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.Treatment;
import com.smartcare.hospital.repository.TreatmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TreatmentService {

    @Autowired
    private TreatmentRepository repository;

    private void validateTreatment(Treatment treatment) {
        if (treatment.getDiagnosis() == null || treatment.getDiagnosis().trim().isEmpty()) {
            throw new IllegalArgumentException("Diagnosis cannot be empty");
        }
        if (treatment.getTreatmentDate() == null) {
            throw new IllegalArgumentException("Treatment date cannot be empty");
        }
    }

    public List<Treatment> getAll() { return repository.findAll(); }

    public Treatment getById(int id) { return repository.findById(id).orElse(null); }

    public Treatment create(Treatment item) {
        validateTreatment(item);
        return repository.save(item);
    }

    public Treatment update(int id, Treatment updatedItem) {
        Treatment existing = repository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Treatment not found with ID: " + id);
        }
        existing.setDiagnosis(updatedItem.getDiagnosis());
        existing.setPrescription(updatedItem.getPrescription());
        existing.setNotes(updatedItem.getNotes());
        existing.setTreatmentDate(updatedItem.getTreatmentDate());
        existing.setAppointmentId(updatedItem.getAppointmentId());
        validateTreatment(existing);
        return repository.save(existing);
    }

    public void delete(int id) { repository.deleteById(id); }
}
