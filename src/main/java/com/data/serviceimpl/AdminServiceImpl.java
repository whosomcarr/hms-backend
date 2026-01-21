package com.data.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.dto.booking.BookingResponseDto;
import com.data.dto.room.RoomRequestDto;
import com.data.dto.room.RoomResponseDto;
import com.data.exception.ResourceNotFoundException;
import com.data.exception.RoomNotAvailableException;
import com.data.model.Booking;
import com.data.model.Room;
import com.data.repository.BookingRepository;
import com.data.repository.RoomRepository;
import com.data.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    // ================= ADD ROOM =================
    @Override
    public RoomResponseDto addRoom(RoomRequestDto dto) {

        if (roomRepository.existsByRoomNumber(dto.getRoomNumber())) {
            throw new RoomNotAvailableException("Room already exists");
        }

        Room room = new Room();
        room.setRoomNumber(dto.getRoomNumber());
        room.setRoomType(dto.getRoomType());
        room.setPricePerNight(dto.getPricePerNight());
        room.setCapacity(dto.getCapacity());
        room.setAvailable(dto.getAvailable());
        room.setImageUrl(dto.getImageUrl());

        Room saved = roomRepository.save(room);
        return mapToDto(saved);
    }

    // ================= UPDATE ROOM =================
    @Override
    public RoomResponseDto updateRoom(Long roomId, RoomResponseDto dto) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        room.setRoomNumber(dto.getRoomNumber());
        room.setRoomType(dto.getRoomType());
        room.setPricePerNight(dto.getPricePerNight());
        room.setCapacity(dto.getCapacity());
        room.setAvailable(dto.getAvailable());
        room.setImageUrl(dto.getImageUrl());

        Room updated = roomRepository.save(room);
        return mapToDto(updated);
    }

    // ================= DELETE ROOM =================
    @Override
    public void deleteRoom(Long roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        roomRepository.delete(room);
    }

    // ================= GET ALL ROOMS =================
    @Override
    public List<RoomResponseDto> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    // ================= GET ROOM BY ID =================
    @Override
    public RoomResponseDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        return mapToDto(room);
    }

    // ================= GET ALL BOOKINGS (ADMIN) =================
    @Override
    public List<BookingResponseDto> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(this::mapBookingToDto)
                .toList();
    }

    // ================= ROOM MAPPER =================
    private RoomResponseDto mapToDto(Room room) {
        RoomResponseDto dto = new RoomResponseDto();
        dto.setId(room.getId());
        dto.setRoomNumber(room.getRoomNumber());
        dto.setRoomType(room.getRoomType());
        dto.setPricePerNight(room.getPricePerNight());
        dto.setCapacity(room.getCapacity());
        dto.setAvailable(room.getAvailable());
        dto.setImageUrl(room.getImageUrl());
        return dto;
    }

    // ================= BOOKING MAPPER =================
    private BookingResponseDto mapBookingToDto(Booking booking) {
        BookingResponseDto dto = new BookingResponseDto();
        dto.setBookingId(booking.getId());
        dto.setUserEmail(booking.getUser().getEmail());
        dto.setRoomNumber(booking.getRoom().getRoomNumber());
        dto.setCheckInDate(booking.getCheckInDate());
        dto.setCheckOutDate(booking.getCheckOutDate());
        dto.setBookingStatus(booking.getBookingStatus());
        return dto;
    }
}