package com.data.service;

import java.util.List;

import com.data.dto.room.RoomResponseDto;

public interface RoomService {
	
	
	RoomResponseDto addRoom(RoomResponseDto roomResponseDto);
	
	RoomResponseDto updateRoom(Long roomId, RoomResponseDto roomResponseDto);
	
	void deleteRoom(Long roomId);
	
	List<RoomResponseDto> getAllRooms();
	
	RoomResponseDto getRoomById(Long roomId);
	
	List<RoomResponseDto> getAvailableRooms();
	

}
