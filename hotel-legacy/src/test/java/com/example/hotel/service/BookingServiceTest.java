package com.example.hotel.service;

import com.example.hotel.dto.BookingRequest;
import com.example.hotel.model.Booking;
import com.example.hotel.model.Guest;
import com.example.hotel.model.Room;
import com.example.hotel.repository.BookingRepository;
import com.example.hotel.repository.GuestRepository;
import com.example.hotel.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;
    @Mock
    private RoomRepository roomRepository;
    @Mock
    private GuestRepository guestRepository;

    @InjectMocks
    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        Room room = new Room("101", "SINGLE", new BigDecimal("100.00"));
        Guest guest = new Guest("Ana Torres", "ana@example.com");
        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));
        when(guestRepository.findById(1L)).thenReturn(Optional.of(guest));
        when(bookingRepository.save(any(Booking.class))).thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    void calculaElPrecioDeUnaEstanciaDentroDelMismoMes() {
        BookingRequest request = new BookingRequest(1L, 1L,
                LocalDate.of(2030, 1, 10), LocalDate.of(2030, 1, 13));

        Booking booking = bookingService.create(request);

        // 3 noches x 100.00
        assertThat(booking.getTotalPrice()).isEqualByComparingTo("300.00");
    }

    @Test
    void calculaElPrecioDeUnaEstanciaQueCruzaDeMes() {
        BookingRequest request = new BookingRequest(1L, 1L,
                LocalDate.of(2030, 1, 10), LocalDate.of(2030, 2, 12));

        Booking booking = bookingService.create(request);

        // 33 noches x 100.00
        assertThat(booking.getTotalPrice()).isEqualByComparingTo("3300.00");
    }
}
