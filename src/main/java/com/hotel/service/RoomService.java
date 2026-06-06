package com.hotel.service;

import com.hotel.dto.*;
import com.hotel.exception.ResourceNotFoundException;
import com.hotel.model.*;
import com.hotel.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RoomService {

    private final RoomRepository roomRepository;

    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    public List<Room> findAvailableRooms() {
        return roomRepository.findByAvailable(true);
    }

    public List<Room> findByType(String type) {
        return roomRepository.findByRoomTypeAndAvailable(type, true);
    }

    public List<Room> findByCapacity(Integer capacity) {
        return roomRepository.findByCapacityGreaterThanEqual(capacity);
    }

    public Room findById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("房间不存在，ID: " + id));
    }

    public Room create(RoomDTO dto) {
        if (roomRepository.existsByRoomNumber(dto.getRoomNumber())) {
            throw new IllegalArgumentException("房间号已存在: " + dto.getRoomNumber());
        }
        Room room = Room.builder()
                .roomNumber(dto.getRoomNumber())
                .roomType(dto.getRoomType())
                .price(dto.getPrice())
                .capacity(dto.getCapacity())
                .floor(dto.getFloor())
                .description(dto.getDescription())
                .imageUrl(dto.getImageUrl())
                .available(dto.getAvailable() != null ? dto.getAvailable() : true)
                .build();
        return roomRepository.save(room);
    }

    public Room update(Long id, RoomDTO dto) {
        Room room = findById(id);
        room.setRoomNumber(dto.getRoomNumber());
        room.setRoomType(dto.getRoomType());
        room.setPrice(dto.getPrice());
        room.setCapacity(dto.getCapacity());
        room.setFloor(dto.getFloor());
        room.setDescription(dto.getDescription());
        room.setImageUrl(dto.getImageUrl());
        room.setAvailable(dto.getAvailable());
        return roomRepository.save(room);
    }

    public void delete(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new ResourceNotFoundException("房间不存在，ID: " + id);
        }
        roomRepository.deleteById(id);
    }

    public void toggleAvailability(Long id) {
        Room room = findById(id);
        room.setAvailable(!room.getAvailable());
        roomRepository.save(room);
    }
}