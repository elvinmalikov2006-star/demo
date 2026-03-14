package com.example.demo.BookReservation.exceptions;

public class YouAreNotAdminException extends RuntimeException{
    public YouAreNotAdminException(String message) {
        super(message);
    }
}
