package com.data.dto.room;

public interface RoomProjectionDto {
	
	Long getId();
	String getRoomNumber();
	String getRoomType();
	int  getCapacity();
	Double getPricePerNight();
	boolean getAvailable();

}
