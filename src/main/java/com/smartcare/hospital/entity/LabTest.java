package com.smartcare.hospital.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "LabTest")
public class LabTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LabTestID")
    private int labTestId;

    @Column(name = "TestName")
    private String testName;

    @Column(name = "TestDate")
    private LocalDate testDate;

    @Column(name = "TestResult")
    private String testResult;

    @Column(name = "TechnicianName")
    private String technicianName;

    @Enumerated(EnumType.STRING)
    @Column(name = "TestStatus")
    private TestStatus testStatus;

    public enum TestStatus {
        Pending, Completed
    }

    @Column(name = "PatientID")
    private int patientId;

    @Column(name = "DoctorID")
    private int doctorId;

    public int getLabTestId() { return labTestId; }
    public void setLabTestId(int labTestId) { this.labTestId = labTestId; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }
    public LocalDate getTestDate() { return testDate; }
    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }
    public String getTestResult() { return testResult; }
    public void setTestResult(String testResult) { this.testResult = testResult; }
    public String getTechnicianName() { return technicianName; }
    public void setTechnicianName(String technicianName) { this.technicianName = technicianName; }
    public TestStatus getTestStatus() { return testStatus; }
    public void setTestStatus(TestStatus testStatus) { this.testStatus = testStatus; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
}
