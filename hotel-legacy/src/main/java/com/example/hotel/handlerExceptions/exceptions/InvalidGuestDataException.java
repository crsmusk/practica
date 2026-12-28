package com.example.hotel.handlerExceptions.exceptions;

public class InvalidGuestDataException extends RuntimeException {

    public InvalidGuestDataException(String message) {
        super(message);
    }
}
