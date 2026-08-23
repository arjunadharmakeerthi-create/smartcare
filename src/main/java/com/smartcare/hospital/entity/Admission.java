package com.smartcare.hospital.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Admission")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AdmissionID")
    private int admissionId;

    @Column(name = "AdmissionDate")
    private LocalDate admissionDate;

    @Column(name = "DischargeDate")
    private LocalDate dischargeDate;

    @Column(name = "BedNumber")
    private String bedNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "AdmissionStatus")
    private AdmissionStatus admissionStatus;

    public enum AdmissionStatus {
        Admitted, Discharged
    }

    @Column(name = "RoomID")
    private int roomId;

    @Column(name = "PatientID")
    private int patientId;

    @Column(name = "DoctorID")
    private int doctorId;

    public int getAdmissionId() { return admissionId; }
    public void setAdmissionId(int admissionId) { this.admissionId = admissionId; }
    public LocalDate getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDate admissionDate) { this.admissionDate = admissionDate; }
    public LocalDate getDischargeDate() { return dischargeDate; }
    public void setDischargeDate(LocalDate dischargeDate) { this.dischargeDate = dischargeDate; }
    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }
    public AdmissionStatus getAdmissionStatus() { return admissionStatus; }
    public void setAdmissionStatus(AdmissionStatus admissionStatus) { this.admissionStatus = admissionStatus; }
    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
}
