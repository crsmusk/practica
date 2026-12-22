package com.example.hotel.controller;

import com.example.hotel.model.Guest;
import com.example.hotel.service.GuestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @GetMapping
    public List<Guest> findAll() {
        return guestService.findAll();
    }

    @PostMapping
    public Guest create(@RequestBody Guest guest) {
        return guestService.create(guest);
    }
}
