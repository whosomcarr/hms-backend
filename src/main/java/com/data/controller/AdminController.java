package com.data.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.data.dto.booking.BookingResponseDto;
import com.data.dto.room.RoomRequestDto;
import com.data.dto.room.RoomResponseDto;
import com.data.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/rooms")
    public ResponseEntity<RoomResponseDto> addRoom(
             @RequestBody RoomRequestDto dto
    ) {
        return ResponseEntity.ok(adminService.addRoom(dto));
    }

    @PutMapping("/rooms/{roomId}")
    public ResponseEntity<RoomResponseDto> updateRoom(
            @PathVariable Long roomId,
            @Valid@ RequestBody RoomResponseDto dto
    ) {
        return ResponseEntity.ok(adminService.updateRoom(roomId, dto));
    }

    @DeleteMapping("/rooms/{roomId}")
    public ResponseEntity<String> deleteRoom(
            @PathVariable Long roomId
    ) {
        adminService.deleteRoom(roomId);
        return ResponseEntity.ok("Room deleted");
    }

    @GetMapping("/rooms")
    public ResponseEntity<List<RoomResponseDto>> getAllRooms() {
        return ResponseEntity.ok(adminService.getAllRooms());
    }

    @GetMapping("/bookings")
    public ResponseEntity<List<BookingResponseDto>> getAllBookings() {
        return ResponseEntity.ok(adminService.getAllBookings());
    }
}