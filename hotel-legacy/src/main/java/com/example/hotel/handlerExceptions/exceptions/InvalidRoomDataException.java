package com.example.hotel.handlerExceptions.exceptions;

public class InvalidRoomDataException extends RuntimeException {

    public InvalidRoomDataException(String message) {
        super(message);
    }
}
