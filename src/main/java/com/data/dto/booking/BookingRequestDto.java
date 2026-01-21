package com.data.dto.booking;

import java.time.LocalDate;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequestDto {
	
	@NotNull(message = "Room ID is required")
	private Long roomId;
	
	@NotNull(message = "Check-in date is required")
	@Future(message = "Check-in date must be in the future")
	private LocalDate checkInDate ;
	
	@NotNull(message = "Cheack-out date is required")
	@Future(message = "Check-out date must be in the Future")
	private LocalDate checkOutDate ;
	
	

}
