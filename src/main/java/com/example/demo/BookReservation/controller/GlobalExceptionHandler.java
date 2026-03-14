package com.example.demo.BookReservation.controller;

import com.example.demo.BookReservation.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.example.demo.BookReservation.constants.ExceptionResponseCode.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookIsNotFountException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handler(BookIsNotFountException exception){
        return new ExceptionResponse(BOOK_NOT_FOUNT_CODE, exception.getMessage());
    }

    @ExceptionHandler(UserIsNotFountException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handler(UserIsNotFountException exception){
        return new ExceptionResponse(USER_NOT_FOUNT_CODE, exception.getMessage());
    }

    @ExceptionHandler(ReservationIsNotFountException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handler(ReservationIsNotFountException exception){
        return new ExceptionResponse(RESERVATION_NOT_FOUNT_CODE, exception.getMessage());
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handler(InsufficientBalanceException exception){
        return new ExceptionResponse(INSUFFICIENT_BALANCE_CODE, exception.getMessage());
    }

    @ExceptionHandler(NotAvailableStockException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handler(NotAvailableStockException exception){
        return new ExceptionResponse(NOT_AVAILABLE_STOCK_CODE, exception.getMessage());
    }

    @ExceptionHandler(YouAreNotAdminException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ExceptionResponse handler(YouAreNotAdminException exception){
        return new ExceptionResponse(NOT_ADMIN, exception.getMessage());
    }

}
