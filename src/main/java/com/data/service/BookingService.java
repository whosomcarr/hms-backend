package com.data.service;

import java.util.List;

import com.data.dto.booking.BookingRequestDto;
import com.data.dto.booking.BookingResponseDto;

public interface BookingService {

//    BookingResponseDto createBooking(String userEmail, BookingRequestDto request);
    BookingResponseDto createBooking(BookingRequestDto request, String email);
    List<BookingResponseDto> getBookingsByUser(String email);
    List<BookingResponseDto> getAllBookings();
    void cancelBooking(Long bookingId, String email);
    void updateBookingStatus(Long bookingId, String status);
}
