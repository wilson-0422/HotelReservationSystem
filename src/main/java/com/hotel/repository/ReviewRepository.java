package com.hotel.repository;

import com.hotel.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByRoomId(Long roomId);

    List<Review> findByCustomerId(Long customerId);

    List<Review> findByRating(Integer rating);

    List<Review> findByRoomIdOrderByReviewDateDesc(Long roomId);
}