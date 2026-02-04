package com.coding.airBnbApp.Service;

import com.coding.airBnbApp.Dto.RoomDto;

import java.util.List;

public interface RoomService {

    RoomDto createNewRoom(Long hotelId , RoomDto roomDto);

    List<RoomDto> getAllRoomsInHotel(Long HotelId);

    RoomDto getRoomById(Long roomId);

    void deleteRoomById(Long roomId);
}
