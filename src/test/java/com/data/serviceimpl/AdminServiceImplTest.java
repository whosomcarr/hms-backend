
package com.data.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.data.dto.room.RoomRequestDto;
import com.data.dto.room.RoomResponseDto;
import com.data.model.Room;
import com.data.repository.BookingRepository;
import com.data.repository.RoomRepository;

@ExtendWith(MockitoExtension.class)
class AdminServiceImplTest {
	@Mock
	private RoomRepository roomRepository;

	@Mock
	private BookingRepository bookingRepository;
	
	@InjectMocks
	private AdminServiceImpl adminService;
	
	@Test
	void addRoom_success() {

	    RoomRequestDto dto = new RoomRequestDto();
	    dto.setRoomNumber("101");
	    dto.setRoomType("DELUXE");
	    dto.setPricePerNight(2500.0);
	    dto.setCapacity(5);
//	    dto.setAvailable(true);

	    Room savedRoom = new Room();
	    savedRoom.setId(1L);
	    savedRoom.setRoomNumber("101");
	    savedRoom.setRoomType("DELUXE");
	    savedRoom.setPricePerNight(2500.0);
	    savedRoom.setCapacity(5);
	    savedRoom.setAvailable(true);

	    when(roomRepository.save(any(Room.class)))
	            .thenReturn(savedRoom);

	    RoomResponseDto response = adminService.addRoom(dto);

	    assertNotNull(response);
	    assertEquals("101", response.getRoomNumber());
	    assertEquals(5, response.getCapacity());

	    verify(roomRepository, times(1))
	            .save(any(Room.class));
	}
	
}


