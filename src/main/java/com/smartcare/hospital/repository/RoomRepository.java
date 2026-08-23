package com.smartcare.hospital.repository;

import com.smartcare.hospital.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Integer> {
}