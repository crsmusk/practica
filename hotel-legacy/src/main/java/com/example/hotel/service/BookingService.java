package com.example.hotel.service;

import com.example.hotel.dto.BookingRequest;
import com.example.hotel.handlerExceptions.exceptions.BookingNotFoundException;
import com.example.hotel.handlerExceptions.exceptions.GuestNotFoundException;
import com.example.hotel.handlerExceptions.exceptions.RoomNotFoundException;
import com.example.hotel.model.Booking;
import com.example.hotel.model.Guest;
import com.example.hotel.model.Room;
import com.example.hotel.repository.BookingRepository;
import com.example.hotel.repository.GuestRepository;
import com.example.hotel.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Period;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final GuestRepository guestRepository;

    public BookingService(BookingRepository bookingRepository,
                          RoomRepository roomRepository,
                          GuestRepository guestRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.guestRepository = guestRepository;
    }

    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    public Booking findById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Reserva no encontrada con id: " + id));
    }

    public Booking create(BookingRequest request) {
        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> new RoomNotFoundException("Habitacion no encontrada con id: " + request.roomId()));
        Guest guest = guestRepository.findById(request.guestId())
                .orElseThrow(() -> new GuestNotFoundException("Huesped no encontrado con id: " + request.guestId()));

        // calculamos las noches de la estancia
        Period period = Period.between(request.checkIn(), request.checkOut());
        int nights = period.getDays();

        BigDecimal total = room.getPricePerNight().multiply(BigDecimal.valueOf(nights));

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setGuest(guest);
        booking.setCheckIn(request.checkIn());
        booking.setCheckOut(request.checkOut());
        booking.setTotalPrice(total);
        booking.setStatus("CONFIRMED");

        System.out.println("Reserva creada para " + guest.getName() + " en habitacion " + room.getNumber());

        return bookingRepository.save(booking);
    }
}
