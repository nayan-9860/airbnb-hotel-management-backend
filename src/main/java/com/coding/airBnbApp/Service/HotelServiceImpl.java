package com.coding.airBnbApp.Service;



import com.coding.airBnbApp.Dto.HotelDto;
import com.coding.airBnbApp.Dto.HotelInfoDto;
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
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{
    private final RoomRepository roomRepository;


    private final HotelRepository hotelRepository;  //Constructor injection
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;


    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("creating a new hotel with name : {}" , hotelDto.getName());
        Hotel hotel = modelMapper.map(hotelDto , Hotel.class);
        hotel.setActive(false);

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        hotel.setOwner(user);

        hotel = hotelRepository.save(hotel);
        log.info("created a new hotel with id: {}" , hotelDto.getId());
        return  modelMapper.map(hotel , HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("Getting the hotel with id: {}" , id);
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("hotel not found with id: " + id));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(user.equals(hotel.getOwner())){
            throw new UnAuthorizedException("this user does not owns this hotel with id : " + id);
        }

        return modelMapper.map(hotel , HotelDto.class);
    }

    @Override
    public HotelDto updateHotelById(Long id, HotelDto hotelDto) {
        log.info("updating the hotel with id: {}" , id);
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("hotel not found with this id : " + id));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(user.equals(hotel.getOwner())){
            throw new UnAuthorizedException("this user does not owns this hotel with id : " + id);
        }

        modelMapper.map(hotelDto , hotel);
        hotel.setId(id);
        hotel = hotelRepository.save(hotel);
        return modelMapper.map(hotel , HotelDto.class);
    }

    @Override
    @Transactional
    public void deleteHotelById(Long id) {
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("hotel not found with id: " + id));


        for(Room room : hotel.getRooms()){
            inventoryService.deleteFutureInventories(room);
            roomRepository.deleteById(room.getId());
        }
        hotelRepository.deleteById(id);

    }

    @Override
    @Transactional
    public void activateHotel(Long hotelId) {
        log.info("activating the hotel with id : " + hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("hotel not found with id: " + hotelId));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(user.equals(hotel.getOwner())){
            throw new UnAuthorizedException("this user does not owns this hotel with id : " + hotelId);
        }

        hotel.setActive(true);


        hotel.setActive(true);

        for(Room room : hotel.getRooms()){
            inventoryService.initialiseRoomForAYear(room);
        }

    }

    //public method
    @Override
    public @Nullable HotelInfoDto getHotelInfoById(Long hotelId) {
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() ->new ResourceNotFoundException("hotel not found with id : " + hotelId));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(user.equals(hotel.getOwner())){
            throw new UnAuthorizedException("this user does not owns this hotel with id : " + hotelId);
        }

        List<RoomDto> rooms = hotel.getRooms()
                .stream()
                .map((element) -> modelMapper.map(element , RoomDto.class))
                .toList();


        return new HotelInfoDto(modelMapper.map(hotel , HotelDto.class) , rooms);
    }


}
