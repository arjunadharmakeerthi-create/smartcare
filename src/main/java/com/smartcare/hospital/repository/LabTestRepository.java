package com.smartcare.hospital.repository;

import com.smartcare.hospital.entity.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabTestRepository extends JpaRepository<LabTest, Integer> {
}