package com.hotel.service;

import com.hotel.dto.PaymentDTO;
import com.hotel.exception.ResourceNotFoundException;
import com.hotel.model.Payment;
import com.hotel.model.Reservation;
import com.hotel.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final ReservationRepository reservationRepository;

    public List<Payment> findAll() {
        return paymentRepository.findAll();
    }

    public Payment findById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("支付记录不存在，ID: " + id));
    }

    public List<Payment> findByReservationId(Long reservationId) {
        return paymentRepository.findByReservationId(reservationId);
    }

    public Payment create(PaymentDTO dto) {
        Reservation reservation = reservationRepository.findById(dto.getReservationId())
                .orElseThrow(() -> new ResourceNotFoundException("预订不存在"));

        Payment payment = Payment.builder()
                .paymentNumber("PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .reservation(reservation)
                .amount(dto.getAmount())
                .paymentMethod(dto.getPaymentMethod())
                .paymentDate(LocalDateTime.now())
                .status("已完成")
                .build();

        return paymentRepository.save(payment);
    }
}