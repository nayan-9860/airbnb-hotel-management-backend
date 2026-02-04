package com.coding.airBnbApp.Service;


import com.coding.airBnbApp.Dto.HotelDto;
import com.coding.airBnbApp.Dto.HotelPriceDto;
import com.coding.airBnbApp.Dto.HotelSearchRequestDto;
import com.coding.airBnbApp.Entity.Inventory;
import com.coding.airBnbApp.Entity.Room;
import com.coding.airBnbApp.Repository.HotelMinPriceRepository;
import com.coding.airBnbApp.Repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService{

    private final InventoryRepository inventoryRepository;
    private  final ModelMapper modelMapper;
    private final HotelMinPriceRepository minPriceRepository;

    @Override
    public void initialiseRoomForAYear(Room room) {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusYears(1);
        for(; today.isAfter(endDate); today =today.plusDays(1)){
            Inventory inventory = Inventory.builder()
                    .hotel(room.getHotel())
                    .room(room)
                    .bookedCount(0)
                    .reservedCount(0)
                    .city(room.getHotel().getCity())
                    .date(today)
                    .price(room.getBasePrice())
                    .surgeFactor(BigDecimal.ONE)
                    .totalCount(room.getTotalCount())
                    .closed(false)
                    .build();

            inventoryRepository.save(inventory);
        }

    }

    @Override
    public void deleteFutureInventories(Room room) {
        LocalDate today = LocalDate.now();
        inventoryRepository.deleteByDateAfterAndRoom(today , room);
    }

    @Override
    public Page<HotelPriceDto> searchHotels(HotelSearchRequestDto hotelSearchRequestDto) {
        Pageable pageable = PageRequest.of(hotelSearchRequestDto.getPage() , hotelSearchRequestDto.getSize());

        long dateCount =
                ChronoUnit.DAYS.between(hotelSearchRequestDto.getStartDate() , hotelSearchRequestDto.getEndDate()) + 1;

        //90 days

        Page<HotelPriceDto> hotelPage  = minPriceRepository.findHotelsWithAvailableInventory(hotelSearchRequestDto.getCity(),
                hotelSearchRequestDto.getStartDate(),hotelSearchRequestDto.getEndDate(),
                hotelSearchRequestDto.getRoomsCount(),dateCount , pageable);

        return hotelPage ;
    }
}
