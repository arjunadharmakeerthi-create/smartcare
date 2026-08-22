package com.smartcare.hospital.repository;

import com.smartcare.hospital.entity.Doctor;
import com.smartcare.hospital.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

}