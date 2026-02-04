package com.coding.airBnbApp.Service;

import com.coding.airBnbApp.Dto.HotelDto;
import com.coding.airBnbApp.Dto.HotelPriceDto;
import com.coding.airBnbApp.Dto.HotelSearchRequestDto;
import com.coding.airBnbApp.Entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initialiseRoomForAYear(Room room);

    void deleteFutureInventories(Room room);


    Page<HotelPriceDto> searchHotels(HotelSearchRequestDto hotelSearchRequestDto);
}
