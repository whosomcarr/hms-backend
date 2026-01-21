package com.data.serviceimpl;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.dto.booking.BookingRequestDto;
import com.data.dto.booking.BookingResponseDto;
import com.data.model.Booking;
import com.data.model.Room;
import com.data.model.User;
import com.data.repository.BookingRepository;
import com.data.repository.RoomRepository;
import com.data.repository.UserRepository;
import com.data.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public BookingResponseDto createBooking(BookingRequestDto request, String email) {

        // 1️⃣ User
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // 2️⃣ Room
        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        // 3️⃣ Room availability
        if (Boolean.FALSE.equals(room.getAvailable())) {
            throw new IllegalStateException("Room already booked");
        }

        // 4️⃣ Date validation
        if (!request.getCheckOutDate().isAfter(request.getCheckInDate())) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }

        long days = ChronoUnit.DAYS.between(
                request.getCheckInDate(),
                request.getCheckOutDate()
        );

        double totalAmount = days * room.getPricePerNight();

        // 5️⃣ Booking entity
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoom(room);
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());
        booking.setTotalAmount(totalAmount);
        booking.setBookingStatus("CONFIRMED");

        // 6️⃣ Update room availability
        room.setAvailable(false);
        roomRepository.save(room); // 🔥 MISSING BEFORE — NOW FIXED

        Booking savedBooking = bookingRepository.save(booking);

        // 7️⃣ Response DTO
        BookingResponseDto dto = new BookingResponseDto();
        dto.setBookingId(savedBooking.getId());
        dto.setRoomNumber(room.getRoomNumber());
        dto.setCheckInDate(savedBooking.getCheckInDate());
        dto.setCheckOutDate(savedBooking.getCheckOutDate());
        dto.setBookingStatus(savedBooking.getBookingStatus());
        dto.setTotalAmount(savedBooking.getTotalAmount());

        return dto;
    }

    // =============================

    @Override
    public List<BookingResponseDto> getBookingsByUser(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return bookingRepository.findByUser(user)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<BookingResponseDto> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public void cancelBooking(Long bookingId, String email) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        if (!booking.getUser().getEmail().equals(email)) {
            throw new SecurityException("Unauthorized cancellation");
        }

        Room room = booking.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);

        bookingRepository.delete(booking);
    }

    @Override
    public void updateBookingStatus(Long bookingId, String status) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        booking.setBookingStatus(status);
        bookingRepository.save(booking);
    }

    // =============================

    private BookingResponseDto mapToDto(Booking booking) {

        BookingResponseDto dto = new BookingResponseDto();
        dto.setBookingId(booking.getId());
        dto.setRoomNumber(booking.getRoom().getRoomNumber());
        dto.setCheckInDate(booking.getCheckInDate());
        dto.setCheckOutDate(booking.getCheckOutDate());
        dto.setBookingStatus(booking.getBookingStatus());
        dto.setTotalAmount(booking.getTotalAmount());

        return dto;
    }
}