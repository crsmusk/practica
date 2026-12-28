package com.example.hotel.handlerExceptions.exceptions;

public class InvalidBookingDataException extends RuntimeException {

    public InvalidBookingDataException(String message) {
        super(message);
    }
}
