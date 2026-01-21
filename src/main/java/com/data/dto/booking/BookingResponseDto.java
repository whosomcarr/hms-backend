package com.data.dto.booking;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class BookingResponseDto {
	
	private Long bookingId ;
	
	private String userEmail ;
	
	private String roomNumber ;
	
	private LocalDate checkInDate ;
	
	private LocalDate checkOutDate ;
	
	private Double totalAmount ;
	
	private String bookingStatus ;

}
