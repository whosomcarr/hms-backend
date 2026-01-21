package com.data.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.model.Booking;
import com.data.model.Room;
import com.data.model.User;

public interface BookingRepository extends JpaRepository<Booking, Long>{
   
	List<Booking> findByUser(User user);
	
	List<Booking> findByRoom(Room room);
	
	List<Booking> findByRoomAndCheckOutDateAfterAndCheckInDateBefore(
	  Room room ,
	  LocalDate checkInDate,
	  LocalDate checkOutDate
	  );
}
