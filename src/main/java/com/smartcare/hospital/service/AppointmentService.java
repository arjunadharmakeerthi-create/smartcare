package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.Appointment;
import com.smartcare.hospital.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    private void validateAppointment(Appointment appointment) {
        if (appointment.getAppointmentDate() == null) {
            throw new IllegalArgumentException("Appointment date cannot be empty");
        }
        if (appointment.getAppointmentDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Appointment date cannot be in the past");
        }
        if (appointment.getAppointmentTime() == null) {
            throw new IllegalArgumentException("Appointment time cannot be empty");
        }

        // Business rule: prevent double-booking the same doctor at the same date+time
        List<Appointment> clashes = repository.findByDoctorIdAndAppointmentDateAndAppointmentTime(
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime()
        );

        boolean hasClash = clashes.stream()
                .anyMatch(existing -> existing.getAppointmentId() != appointment.getAppointmentId());

        if (hasClash) {
            throw new IllegalArgumentException(
                    "This doctor already has an appointment at that date and time");
        }
    }

    public List<Appointment> getAll() { return repository.findAll(); }

    public Appointment getById(int id) { return repository.findById(id).orElse(null); }

    public Appointment create(Appointment item) {
        validateAppointment(item);
        return repository.save(item);
    }

    public Appointment update(int id, Appointment updatedItem) {
        Appointment existing = repository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Appointment not found with ID: " + id);
        }
        existing.setAppointmentDate(updatedItem.getAppointmentDate());
        existing.setAppointmentTime(updatedItem.getAppointmentTime());
        existing.setAppointmentStatus(updatedItem.getAppointmentStatus());
        existing.setConsultationRoom(updatedItem.getConsultationRoom());
        existing.setPatientId(updatedItem.getPatientId());
        existing.setDoctorId(updatedItem.getDoctorId());
        validateAppointment(existing);
        return repository.save(existing);
    }

    public void delete(int id) { repository.deleteById(id); }
}