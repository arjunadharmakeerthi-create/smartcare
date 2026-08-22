package com.smartcare.hospital.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Patient")
@AttributeOverrides({
        @AttributeOverride(name = "name", column = @Column(name = "PatientName")),
        @AttributeOverride(name = "contactNumber", column = @Column(name = "ContactInfo"))
})
public class Patient extends Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PatientID")
    private int patientId;

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "Gender")
    private Gender gender;

    public enum Gender {
        Male, Female, Other
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Column(name = "DoB")
    private LocalDate dob;

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    @Column(name = "Address")
    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Column(name = "BloodGroup")
    private String bloodGroup;

    public String getBloodgroup() {
        return bloodGroup;
    }

    public void setBloodgroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    @Column(name = "EmergencyContact")
    private String emergencycontact;

    public String getEmergencyContact() {
        return emergencycontact;
    }

    public void setEmergencyContact(String emergencycontact) {
        this.emergencycontact = emergencycontact;
    }


}