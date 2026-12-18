package org.example.msuserhotelreservationidtech.exception;

public class CancelationNotAllowedException extends RuntimeException {
    public CancelationNotAllowedException(String message) {
        super(message);
    }
}
