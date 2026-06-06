package com.hotel.service;

import com.hotel.dto.ReservationDTO;
import com.hotel.exception.ResourceNotFoundException;
import com.hotel.model.*;
import com.hotel.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final CustomerRepository customerRepository;

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public List<Reservation> findByCustomerId(Long customerId) {
        return reservationRepository.findByCustomerId(customerId);
    }

    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("预订不存在，ID: " + id));
    }

    public Reservation create(ReservationDTO dto) {
        if (dto.getCheckInDate().isAfter(dto.getCheckOutDate())) {
            throw new IllegalArgumentException("入住日期不能晚于退房日期");
        }

        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("房间不存在"));
        if (!room.getAvailable()) {
            throw new IllegalArgumentException("该房间当前不可预订");
        }
        if (dto.getGuestCount() != null && dto.getGuestCount() > room.getCapacity()) {
            throw new IllegalArgumentException("住客数量超过房间容量 (" + room.getCapacity() + "人)");
        }

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在"));

        long days = ChronoUnit.DAYS.between(dto.getCheckInDate(), dto.getCheckOutDate());
        if (days <= 0) {
            throw new IllegalArgumentException("退房日期必须晚于入住日期至少一天");
        }
        BigDecimal totalPrice = room.getPrice().multiply(BigDecimal.valueOf(days));

        Reservation reservation = Reservation.builder()
                .reservationNumber("RES-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .room(room)
                .customer(customer)
                .checkInDate(dto.getCheckInDate())
                .checkOutDate(dto.getCheckOutDate())
                .totalPrice(totalPrice)
                .status("已确认")
                .specialRequests(dto.getSpecialRequests())
                .guestCount(dto.getGuestCount() != null ? dto.getGuestCount() : 1)
                .build();

        room.setAvailable(false);
        roomRepository.save(room);

        return reservationRepository.save(reservation);
    }

    public Reservation cancel(Long id) {
        Reservation reservation = findById(id);
        if ("已取消".equals(reservation.getStatus())) {
            throw new IllegalArgumentException("该预订已被取消");
        }
        if ("已完成".equals(reservation.getStatus())) {
            throw new IllegalArgumentException("该预订已完成，无法取消");
        }
        reservation.setStatus("已取消");
        Room room = reservation.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);
        return reservationRepository.save(reservation);
    }

    public Reservation complete(Long id) {
        Reservation reservation = findById(id);
        if (!"已确认".equals(reservation.getStatus())) {
            throw new IllegalArgumentException("只有已确认的预订才能标记为完成");
        }
        reservation.setStatus("已完成");
        reservation.getRoom().setAvailable(true);
        roomRepository.save(reservation.getRoom());
        return reservationRepository.save(reservation);
    }
}