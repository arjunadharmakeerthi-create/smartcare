package com.smartcare.hospital.repository;

import com.smartcare.hospital.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Integer> {
}
