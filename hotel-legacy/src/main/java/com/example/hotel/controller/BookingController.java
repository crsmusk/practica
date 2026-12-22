package com.example.hotel.controller;

import com.example.hotel.dto.BookingRequest;
import com.example.hotel.model.Booking;
import com.example.hotel.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<Booking> findAll() {
        return bookingService.findAll();
    }

    @GetMapping("/{id}")
    public Booking findById(@PathVariable Long id) {
        return bookingService.findById(id);
    }

    @PostMapping
    public Booking create(@RequestBody BookingRequest request) {
        return bookingService.create(request);
    }
}
