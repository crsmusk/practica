package com.example.hotel.handlerExceptions.handler;

import com.example.hotel.handlerExceptions.Error;
import com.example.hotel.handlerExceptions.exceptions.BookingNotFoundException;
import com.example.hotel.handlerExceptions.exceptions.DuplicateGuestEmailException;
import com.example.hotel.handlerExceptions.exceptions.DuplicateRoomNumberException;
import com.example.hotel.handlerExceptions.exceptions.GuestNotFoundException;
import com.example.hotel.handlerExceptions.exceptions.InvalidBookingDataException;
import com.example.hotel.handlerExceptions.exceptions.InvalidGuestDataException;
import com.example.hotel.handlerExceptions.exceptions.InvalidIdException;
import com.example.hotel.handlerExceptions.exceptions.InvalidRoomDataException;
import com.example.hotel.handlerExceptions.exceptions.RoomNotAvailableException;
import com.example.hotel.handlerExceptions.exceptions.RoomNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            BookingNotFoundException.class,
            RoomNotFoundException.class,
            GuestNotFoundException.class
    })
    public ResponseEntity<Error> handleNotFound(RuntimeException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler({
            InvalidBookingDataException.class,
            InvalidRoomDataException.class,
            InvalidGuestDataException.class,
            InvalidIdException.class
    })
    public ResponseEntity<Error> handleBadRequest(RuntimeException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler({
            DuplicateRoomNumberException.class,
            RoomNotAvailableException.class,
            DuplicateGuestEmailException.class
    })
    public ResponseEntity<Error> handleConflict(RuntimeException ex) {
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Error> handleUnreadableMessage(HttpMessageNotReadableException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Cuerpo de la solicitud invalido o formato de fecha incorrecto");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Error> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Tipo de parametro invalido: " + ex.getName());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleGeneric(Exception ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor");
    }

    private ResponseEntity<Error> buildResponse(HttpStatus status, String message) {
        Error error = new Error(status.value(), System.currentTimeMillis(), message);
        return ResponseEntity.status(status).body(error);
    }
}
