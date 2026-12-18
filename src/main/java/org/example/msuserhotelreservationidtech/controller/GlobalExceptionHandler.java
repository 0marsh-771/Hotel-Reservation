package org.example.msuserhotelreservationidtech.controller;

import org.example.msuserhotelreservationidtech.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GlobalExceptionResponse handleBookingNotFoundException(BookingNotFoundException ex){
        return new GlobalExceptionResponse(ex.getMessage(), ExceptionConstants.BOOKING_NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GlobalExceptionResponse handleRoomNotFoundException(RoomNotFoundException ex){
        return new GlobalExceptionResponse(ex.getMessage(), ExceptionConstants.ROOM_NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(CheckOutNotAllowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GlobalExceptionResponse handleCheckOutNotAllowedException(CheckOutNotAllowedException ex){
        return new GlobalExceptionResponse(ex.getMessage(), ExceptionConstants.CHECK_OUT_NOT_ALLOWED_EXCEPTION_CODE);
    }


    @ExceptionHandler(CheckInNotAllowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GlobalExceptionResponse handleCheckInNotAllowedException(CheckInNotAllowedException ex){
        return new GlobalExceptionResponse(ex.getMessage(), ExceptionConstants.CHECK_IN_NOT_ALLOWED_EXCEPTION_CODE);
    }

    @ExceptionHandler(CancelationNotAllowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GlobalExceptionResponse handleCancelationNotAllowed(CancelationNotAllowedException ex){
        return new GlobalExceptionResponse(ex.getMessage(), ExceptionConstants.CANCELATION_NOT_ALLOWED_EXCEPTION_CODE);
    }

}
