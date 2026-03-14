package com.example.demo.BookReservation.exceptions;

public class ReservationIsNotFountException extends RuntimeException{
    public ReservationIsNotFountException(String message) {
        super(message);
    }
}
