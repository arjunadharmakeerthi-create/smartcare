package com.smartcare.hospital.controller;

import com.smartcare.hospital.entity.Room;
import com.smartcare.hospital.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    @GetMapping
    public List<Room> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Room getById(@PathVariable int id) { return service.getById(id); }

    @PostMapping
    public Room create(@RequestBody Room item) { return service.create(item); }

    @PutMapping("/{id}")
    public Room update(@PathVariable int id, @RequestBody Room item) { return service.update(id, item); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }
}
