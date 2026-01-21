package com.data.service;

import java.util.List;

//import org.jspecify.annotations.Nullable;

import com.data.dto.booking.BookingResponseDto;
import com.data.dto.room.RoomRequestDto;
import com.data.dto.room.RoomResponseDto;

public interface AdminService {

    RoomResponseDto addRoom(RoomRequestDto dto);

    RoomResponseDto updateRoom(Long roomId, RoomResponseDto dto);

    void deleteRoom(Long roomId);

    List<BookingResponseDto> getAllBookings();
    
    RoomResponseDto getRoomById(Long roomId);

	List<RoomResponseDto>getAllRooms();
}