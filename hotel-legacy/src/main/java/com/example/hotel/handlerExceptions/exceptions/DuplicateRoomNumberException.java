package com.example.hotel.handlerExceptions.exceptions;

public class DuplicateRoomNumberException extends RuntimeException {

    public DuplicateRoomNumberException(String message) {
        super(message);
    }
}
