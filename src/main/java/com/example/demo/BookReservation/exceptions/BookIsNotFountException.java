package com.example.demo.BookReservation.exceptions;

public class BookIsNotFountException extends RuntimeException{
    public BookIsNotFountException(String message) {
        super(message);
    }
}
