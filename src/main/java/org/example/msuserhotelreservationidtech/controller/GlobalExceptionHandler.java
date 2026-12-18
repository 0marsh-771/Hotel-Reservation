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
    public GeneralExceptionResponse handleBookingNotFoundException(BookingNotFoundException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.BOOKING_NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(RoomNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleRoomNotFoundException(RoomNotFoundException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.ROOM_NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(CheckOutNotAllowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleCheckOutNotAllowedException(CheckOutNotAllowedException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.CHECK_OUT_NOT_ALLOWED_EXCEPTION_CODE);
    }


    @ExceptionHandler(CheckInNotAllowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleCheckInNotAllowedException(CheckInNotAllowedException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.CHECK_IN_NOT_ALLOWED_EXCEPTION_CODE);
    }

    @ExceptionHandler(CancelationNotAllowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleCancelationNotAllowed(CancelationNotAllowedException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.CANCELATION_NOT_ALLOWED_EXCEPTION_CODE);
    }

    @ExceptionHandler(CantMaintainRoomException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleMaintenanceNotAllowedException(CantMaintainRoomException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.CANT_MAINTAIN_ROOM_EXCEPTION_CODE);
    }

    @ExceptionHandler(AvailRoomNotAllowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleAvailRoomNotAllowedException(AvailRoomNotAllowedException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.AVAIL_ROOM_NOT_ALLOWED_EXCEPTION_CODE);
    }

    @ExceptionHandler(ItemNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleItemNotFoundResponse(ItemNotFoundException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.ITEM_NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(SameStatusException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleStatusSameException(SameStatusException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.SAME_STATUS_EXCEPTION_CODE);
    }

}
