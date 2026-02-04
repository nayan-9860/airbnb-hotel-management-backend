package com.coding.airBnbApp.Service;

import com.coding.airBnbApp.Dto.HotelDto;
import com.coding.airBnbApp.Dto.HotelInfoDto;
import org.jspecify.annotations.Nullable;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id , HotelDto hotelDto);

    void deleteHotelById(Long id);

    void activateHotel(Long id);

    @Nullable HotelInfoDto getHotelInfoById(Long hotelId);

}
