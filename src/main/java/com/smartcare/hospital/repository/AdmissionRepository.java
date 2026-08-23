package com.smartcare.hospital.repository;

import com.smartcare.hospital.entity.Admission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRepository extends JpaRepository<Admission, Integer> {
}
