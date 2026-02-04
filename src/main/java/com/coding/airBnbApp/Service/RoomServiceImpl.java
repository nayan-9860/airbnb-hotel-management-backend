package com.coding.airBnbApp.Service;

import com.coding.airBnbApp.Dto.RoomDto;
import com.coding.airBnbApp.Entity.Hotel;
import com.coding.airBnbApp.Entity.Room;
import com.coding.airBnbApp.Entity.User;
import com.coding.airBnbApp.Exception.ResourceNotFoundException;
import com.coding.airBnbApp.Exception.UnAuthorizedException;
import com.coding.airBnbApp.Repository.HotelRepository;
import com.coding.airBnbApp.Repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService{

    private final RoomRepository roomRepository;   //constructor injection
    private final ModelMapper modelMapper;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;

    @Override
    @Transactional
    public RoomDto createNewRoom(Long hotelId, RoomDto roomDto) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("hotel not found with id : " + hotelId));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(user.equals(hotel.getOwner())){
            throw new UnAuthorizedException("this user does not owns this hotel with id : " + hotelId);
        }

        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);

        room = roomRepository.saveAndFlush(room); // CRITICAL FIX

        if (hotel.getActive()) {
            inventoryService.initialiseRoomForAYear(room);
        }

        return modelMapper.map(room, RoomDto.class);
    }


    @Override
    public List<RoomDto> getAllRoomsInHotel(Long hotelId) {
        log.info("Getting all room in hotel with id: {}" + hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("hotel not found with id : " + hotelId));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(user.equals(hotel.getOwner())){
            throw new UnAuthorizedException("this user does not owns this hotel with id : " + hotelId);
        }

        return hotel.getRooms()
                .stream()
                .map((element) -> modelMapper.map(element , RoomDto.class)).collect(Collectors.toList());

    }

    @Override
    public RoomDto getRoomById(Long roomId) {
        log.info("Getting the room with id : {}" , roomId);
         Room room = roomRepository
                .findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("room not found with id : " + roomId));

        return modelMapper.map(room , RoomDto.class);
    }

    @Override
    public void deleteRoomById(Long roomId) {
        log.info("Deleting the room with id : " + roomId);
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("room not found with id : " + roomId));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(user.equals(room.getHotel().getOwner())){
            throw new UnAuthorizedException("this user does not owns this room with id : " + roomId);
        }


        inventoryService.deleteFutureInventories(room);
        roomRepository.deleteById(roomId);


    }
}
