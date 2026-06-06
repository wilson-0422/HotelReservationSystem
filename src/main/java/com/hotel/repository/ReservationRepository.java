package com.hotel.repository;

import com.hotel.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByCustomerId(Long customerId);

    List<Reservation> findByRoomId(Long roomId);

    List<Reservation> findByStatus(String status);

    List<Reservation> findByCheckInDateBetween(LocalDate start, LocalDate end);

    boolean existsByReservationNumber(String reservationNumber);
}