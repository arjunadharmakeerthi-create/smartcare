package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.Patient;
import com.smartcare.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    public List<Patient> getAll() {
        return repository.findAll();
    }

    public Patient getById(int id) {

        return repository.findById(id).orElse(null);
    }

    private void validatePatient(Patient patient) {
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be empty");
        }
        if (patient.getContactNumber() == null || patient.getContactNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Patient contact number cannot be empty");
        }
        if (patient.getBloodgroup() == null || patient.getBloodgroup().trim().isEmpty()) {
            throw new IllegalArgumentException("Patient blood group cannot be empty");
        }
        String regex = "^(A|B|AB|O)[+-]$";
        if (!patient.getBloodgroup().trim().toUpperCase().matches(regex)) {
            throw new IllegalArgumentException("Invalid blood group format");
        }
        if(patient.getDob() == null){
            throw new IllegalArgumentException("Patient Birth Date is cannot be empty");
        }
        int age = Period.between(patient.getDob(),LocalDate.now()).getYears();
        if(age > 120 || age < 1){
            throw new IllegalArgumentException("Enter a Realistic Birtdate");
        }
    }

    public Patient create(Patient item) {
        validatePatient(item);
        return repository.save(item);
    }

    public Patient update(int id, Patient updatedItem) {
        Patient existingPatient = repository.findById(id).orElse(null);

        if (existingPatient == null) {
            throw new IllegalArgumentException("Patient not found with ID: " + id);
        }

        existingPatient.setName(updatedItem.getName());
        existingPatient.setContactNumber(updatedItem.getContactNumber());
        existingPatient.setAddress(updatedItem.getAddress());
        existingPatient.setGender(updatedItem.getGender());
        existingPatient.setDob(updatedItem.getDob());
        existingPatient.setBloodgroup(updatedItem.getBloodgroup());
        existingPatient.setEmergencyContact(updatedItem.getEmergencyContact());

        validatePatient(existingPatient);


        return repository.save(existingPatient);

    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}