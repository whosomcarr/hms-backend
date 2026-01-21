package com.data.dto.room;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomResponseDto {

    private Long id;
    private String roomNumber;
    private String roomType;
    private int capacity ;
    private Double pricePerNight;
    private Boolean available;
    private String imageUrl ;

//    public RoomResponseDto(
//            Long id,
//            String roomNumber,
//            String roomType,
//            Double pricePerNight,
//            Boolean available
//    ) {
//        this.id = id;
//        this.roomNumber = roomNumber;
//        this.roomType = roomType;
//        this.pricePerNight = pricePerNight;
//        this.available = available;
//    }
}

