package com.data.dto.room;

//import com.data.model.RoomType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomRequestDto {
	
	@NotBlank(message = "Room number cannot be Empty")
	
	private String roomNumber ;
	
	@NotBlank(message = "Room type is required")
	
	private String roomType ;
	
//	@NotBlank(message = "Price per Night is required")
	@NotNull(message = " price per night required")
	@Positive(message = "Price must be greater than zero")
	private Double pricePerNight ;
	
//	@NotBlank(message = "capacity is required")
	@NotNull(message = "capacity is required")
	@Min(value = 1,message = "Capacity must be atleast one")
	private Integer capacity ;
	
//	@NotBlank(message = "Availability status is required")
	@NotNull(message = "Availability status is required")
	private Boolean available = true ;
	
	@NotNull(message = "image is required")
	private String imageUrl;
	
	public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
//    
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageurl) {
        this.imageUrl = imageurl;
    }

}
