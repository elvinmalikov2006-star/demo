package com.example.demo.BookReservation.exceptions;

public class NotAvailableStockException extends RuntimeException{
    public NotAvailableStockException(String message) {
        super(message);
    }
}
