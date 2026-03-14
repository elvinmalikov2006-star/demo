package com.example.demo.BookReservation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReservationRequestDto {
    private Integer userId;
    private Integer reservationId;
    private Integer bookId;
    private Integer quantity;
    private Integer amount;
}
