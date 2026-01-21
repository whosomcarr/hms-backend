package com.data.model;

import java.util.List;
//import com.data.model.RoomType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
//import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
//@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "rooms")
@Builder

public class Room {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id ;
	
	@Column(nullable =  false, unique = true )
	private String roomNumber;
	
	@Column(nullable =  false , name="roomtype")
//	@Enumerated(EnumType.STRING)
	private String roomType ;
	
	@Column(nullable =  false )
	@Positive
	@NotNull
	private Double pricePerNight ;
	
	@Column(nullable =  false )
	private int capacity ;
	
	@Column(nullable =  false )
	private Boolean available ;
	
	@Column(nullable =  false )
	
	private String imageUrl;
	
	
	@OneToMany(mappedBy = "room" , cascade = CascadeType.ALL ,fetch = FetchType.LAZY)
	private List<Booking> bookings;
//
     public String getRoomType() {
    	 return roomType;
		
	}
//     
	public void setRoomType(String roomType) {
		// TODO Auto-generated method stub
		this.roomType = roomType;
	}
	

}
