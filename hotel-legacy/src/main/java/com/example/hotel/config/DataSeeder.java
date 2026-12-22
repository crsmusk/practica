package com.example.hotel.config;

import com.example.hotel.model.Guest;
import com.example.hotel.model.Room;
import com.example.hotel.repository.GuestRepository;
import com.example.hotel.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/** Carga datos de ejemplo al arrancar la app (base de datos en memoria). */
@Component
public class DataSeeder implements CommandLineRunner {

    private final RoomRepository roomRepository;
    private final GuestRepository guestRepository;

    public DataSeeder(RoomRepository roomRepository, GuestRepository guestRepository) {
        this.roomRepository = roomRepository;
        this.guestRepository = guestRepository;
    }

    @Override
    public void run(String... args) {
        if (roomRepository.count() == 0) {
            roomRepository.save(new Room("101", "SINGLE", new BigDecimal("80.00")));
            roomRepository.save(new Room("102", "DOUBLE", new BigDecimal("120.00")));
            roomRepository.save(new Room("201", "SUITE", new BigDecimal("250.00")));
        }
        if (guestRepository.count() == 0) {
            guestRepository.save(new Guest("Ana Torres", "ana@example.com"));
            guestRepository.save(new Guest("Luis Perez", "luis@example.com"));
        }
    }
}
