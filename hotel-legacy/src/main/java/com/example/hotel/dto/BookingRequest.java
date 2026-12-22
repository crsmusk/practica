package com.example.hotel.dto;

import java.time.LocalDate;

public record BookingRequest(Long roomId, Long guestId, LocalDate checkIn, LocalDate checkOut) {
}
