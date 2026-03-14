package com.example.demo.BookReservation.service;

import com.example.demo.BookReservation.dao.entity.BookEntity;
import com.example.demo.BookReservation.dao.entity.ReservationEntity;
import com.example.demo.BookReservation.dao.entity.UserEntity;
import com.example.demo.BookReservation.dao.repository.BookRepository;
import com.example.demo.BookReservation.dao.repository.ReservationRepository;
import com.example.demo.BookReservation.dao.repository.UserRepository;
import com.example.demo.BookReservation.dto.ReservationRequestDto;
import com.example.demo.BookReservation.exceptions.*;
import com.example.demo.BookReservation.mapper.ReservationMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Transactional
    public void addReservation(ReservationRequestDto reservationRequestDto){
        var book = fetchBookIfExist(reservationRequestDto.getBookId());
        checkStock(book, reservationRequestDto.getQuantity());

        var user = fetchUserIfExist(reservationRequestDto.getUserId());
        checkBalance(user, reservationRequestDto.getAmount());

        book.setStock(book.getStock() - reservationRequestDto.getQuantity());
        user.setBalance(user.getBalance() - reservationRequestDto.getAmount());

        bookRepository.save(book);
        userRepository.save(user);
        reservationRepository.save(ReservationMapper.mapToReservationEntity(reservationRequestDto));
    }

    @Transactional
    public void approveReservation(Integer id, Integer userId){
        var user = fetchUserIfExist(userId);
        if (user.getRoll().equals("ADMIN")){
            var reservation = fetchReservationIfExist(id);
            reservation.setStatus("Approved");
            reservationRepository.save(reservation);
        }
        else {
            throw new YouAreNotAdminException("You are not admin");
        }

    }

    private BookEntity fetchBookIfExist(Integer id){
        var book = bookRepository.findById(id);
        if (book.isEmpty()){
            throw new BookIsNotFountException("Book is not found");
        }
        return book.get();
    }

    private UserEntity fetchUserIfExist(Integer id){
        var user = userRepository.findById(id);
        if (user.isEmpty()){
            throw new UserIsNotFountException("User is not found");
        }
        return user.get();
    }

    private ReservationEntity fetchReservationIfExist(Integer id){
        var repo = reservationRepository.findById(id);
        if (repo.isEmpty()){
            throw new ReservationIsNotFountException("Reservation is not found");
        }
        return repo.get();
    }

    private void checkBalance(UserEntity userEntity, Integer amount){
        if (userEntity.getBalance() < amount){
            throw new InsufficientBalanceException("Insufficient balance");
        }
    }

    private void checkStock(BookEntity book, Integer order){
        if (book.getStock() < order){
            throw new NotAvailableStockException("Stock not available");
        }
    }
}
