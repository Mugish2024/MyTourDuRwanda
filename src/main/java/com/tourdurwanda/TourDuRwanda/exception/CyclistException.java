package com.tourdurwanda.TourDuRwanda.exception;

public class CyclistException extends RuntimeException {
    
    public CyclistException(String message) {
        super(message);
    }

    public CyclistException(String message, Throwable cause) {
        super(message, cause);
    }
} 