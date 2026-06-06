package com.hotel.service;

import com.hotel.dto.ReviewDTO;
import com.hotel.exception.ResourceNotFoundException;
import com.hotel.model.*;
import com.hotel.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final RoomRepository roomRepository;
    private final CustomerRepository customerRepository;

    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    public List<Review> findByRoomId(Long roomId) {
        return reviewRepository.findByRoomIdOrderByReviewDateDesc(roomId);
    }

    public List<Review> findByCustomerId(Long customerId) {
        return reviewRepository.findByCustomerId(customerId);
    }

    public Review findById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("评价不存在，ID: " + id));
    }

    public Review create(ReviewDTO dto) {
        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("房间不存在"));
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在"));

        Review review = Review.builder()
                .customer(customer)
                .room(room)
                .rating(dto.getRating())
                .comment(dto.getComment())
                .reviewDate(LocalDateTime.now())
                .build();

        if (dto.getReservationId() != null) {
            review.setReservation(
                reviewRepository.findById(dto.getReservationId()).orElse(null));
        }

        return reviewRepository.save(review);
    }
}