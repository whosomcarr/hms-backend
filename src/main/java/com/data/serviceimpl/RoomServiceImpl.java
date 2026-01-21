package com.data.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.dto.room.RoomResponseDto;
import com.data.exception.ResourceNotFoundException;
import com.data.model.Room;
import com.data.repository.RoomRepository;
import com.data.service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public RoomResponseDto addRoom(RoomResponseDto dto) {
        Room room = new Room();
        room.setRoomNumber(dto.getRoomNumber());
        room.setRoomType(dto.getRoomType());
        room.setPricePerNight(dto.getPricePerNight());
        room.setCapacity(dto.getCapacity());
        room.setAvailable(dto.getAvailable());
        room.setImageUrl(dto.getImageUrl());

        Room savedRoom = roomRepository.save(room);
        return mapToResponseDto(savedRoom);
    }

    @Override
    public RoomResponseDto updateRoom(Long roomId, RoomResponseDto dto) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        room.setRoomNumber(dto.getRoomNumber());
        room.setRoomType(dto.getRoomType());
        room.setPricePerNight(dto.getPricePerNight());
        room.setCapacity(dto.getCapacity());
        room.setAvailable(dto.getAvailable());
        room.setImageUrl(dto.getImageUrl());

        Room updatedRoom = roomRepository.save(room);
        return mapToResponseDto(updatedRoom);
    }

    @Override
    public void deleteRoom(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        roomRepository.delete(room);
    }

    @Override
    public List<RoomResponseDto> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public RoomResponseDto getRoomById(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        return mapToResponseDto(room);
    }

    // ✅ FIXED MAPPER METHOD (NO CONSTRUCTOR ERROR)
    private RoomResponseDto mapToResponseDto(Room room) {
        RoomResponseDto dto = new RoomResponseDto();
        dto.setId(room.getId());                 // ✅ getId()
        dto.setRoomNumber(room.getRoomNumber());
        dto.setRoomType(room.getRoomType());
        dto.setPricePerNight(room.getPricePerNight());
        dto.setCapacity(room.getCapacity());
        dto.setAvailable(room.getAvailable());// ✅ isAvailable()
        dto.setImageUrl(room.getImageUrl());
        return dto;
    }

	@Override
	public List<RoomResponseDto> getAvailableRooms() {
		// TODO Auto-generated method stub
		return roomRepository.findByAvailable(true).stream().map(this::mapToResponseDto).toList();
	}
}
