package com.smartcare.hospital.service;

import com.smartcare.hospital.entity.Room;
import com.smartcare.hospital.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository repository;

    private static final List<String> VALID_CATEGORIES =
            List.of("ICU", "Private Room", "General Ward", "Consulation");

    private void validateRoom(Room room) {
        if (room.getRoomNumber() == null || room.getRoomNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be empty");
        }
        if (room.getCategory() == null || !VALID_CATEGORIES.contains(room.getCategory())) {
            throw new IllegalArgumentException("Category must be one of: " + VALID_CATEGORIES);
        }
    }

    public List<Room> getAll() { return repository.findAll(); }

    public Room getById(int id) { return repository.findById(id).orElse(null); }

    public Room create(Room item) {
        validateRoom(item);
        return repository.save(item);
    }

    public Room update(int id, Room updatedItem) {
        Room existing = repository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Room not found with ID: " + id);
        }
        existing.setRoomNumber(updatedItem.getRoomNumber());
        existing.setCategory(updatedItem.getCategory());
        existing.setAvailability(updatedItem.isAvailability());
        validateRoom(existing);
        return repository.save(existing);
    }

    public void delete(int id) { repository.deleteById(id); }
}
