package com.example.hotel.handlerExceptions.exceptions;

public class DuplicateGuestEmailException extends RuntimeException {

    public DuplicateGuestEmailException(String message) {
        super(message);
    }
}
