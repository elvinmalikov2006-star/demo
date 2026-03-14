package com.example.demo.BookReservation.mapper;

import com.example.demo.BookReservation.dao.entity.ReservationEntity;
import com.example.demo.BookReservation.dto.ReservationRequestDto;

public class ReservationMapper {

    public static ReservationEntity mapToReservationEntity(ReservationRequestDto reservationRequestDto){
        var entity = new ReservationEntity();
        entity.setUserId(reservationRequestDto.getUserId());
        entity.setId(reservationRequestDto.getReservationId());
        entity.setBookId(reservationRequestDto.getBookId());
        entity.setQuantity(reservationRequestDto.getQuantity());
        entity.setTotalPrice(reservationRequestDto.getAmount());
        return entity;
    }

}
