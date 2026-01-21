package com.data.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.data.dto.room.RoomRequestDto;
import com.data.dto.room.RoomResponseDto;
import com.data.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private AdminService adminService;

    // USER + ADMIN
    @GetMapping
    public ResponseEntity<List<RoomResponseDto>> getAllRooms() {
        return ResponseEntity.ok(adminService.getAllRooms());
    }

    // USER + ADMIN
    @GetMapping("/{id}")
    public ResponseEntity<RoomResponseDto> getRoomById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getRoomById(id));
    }

    // ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<RoomResponseDto> addRoom(
            @Valid @RequestBody RoomRequestDto dto
    ) {
        return ResponseEntity.ok(adminService.addRoom(dto));
    }}