package com.smartcare.hospital.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DepID")
    private int depId;

    @Column(name = "DepName")
    private String depName;

    @Column(name = "Location")
    private String location;

    @Column(name = "HeadDoctorID")
    private Integer headDoctorId;

    public int getDepId() { return depId; }
    public void setDepId(int depId) { this.depId = depId; }
    public String getDepName() { return depName; }
    public void setDepName(String depName) { this.depName = depName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getHeadDoctorId() { return headDoctorId; }
    public void setHeadDoctorId(Integer headDoctorId) { this.headDoctorId = headDoctorId; }
}
