package com.example.demo.BookReservation.controller;

import com.example.demo.BookReservation.dto.ReservationRequestDto;
import com.example.demo.BookReservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addReservation(@RequestBody ReservationRequestDto reservationRequestDto){
        reservationService.addReservation(reservationRequestDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void approveReservation(@PathVariable Integer id, @RequestParam Integer userId){
        reservationService.approveReservation(id, userId);
    }
}
