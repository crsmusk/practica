package com.example.hotel.service;

import com.example.hotel.handlerExceptions.exceptions.RoomNotFoundException;
import com.example.hotel.model.Room;
import com.example.hotel.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    public Room findById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Habitacion no encontrada con id: " + id));
    }

    public Room create(Room room) {
        return roomRepository.save(room);
    }
}
