package com.example.hotel.handlerExceptions.exceptions;

public class GuestNotFoundException extends RuntimeException {

    public GuestNotFoundException(String message) {
        super(message);
    }
}
