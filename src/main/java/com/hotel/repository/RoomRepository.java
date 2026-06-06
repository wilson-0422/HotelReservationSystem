package com.hotel.repository;

import com.hotel.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByAvailable(Boolean available);

    List<Room> findByRoomType(String roomType);

    List<Room> findByRoomTypeAndAvailable(String roomType, Boolean available);

    List<Room> findByCapacityGreaterThanEqual(Integer capacity);

    boolean existsByRoomNumber(String roomNumber);
}