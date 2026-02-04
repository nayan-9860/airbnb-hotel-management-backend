package com.coding.airBnbApp.Controller;


import com.coding.airBnbApp.Dto.HotelDto;
import com.coding.airBnbApp.Dto.HotelInfoDto;
import com.coding.airBnbApp.Dto.HotelPriceDto;
import com.coding.airBnbApp.Dto.HotelSearchRequestDto;
import com.coding.airBnbApp.Service.HotelService;
import com.coding.airBnbApp.Service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;


    @GetMapping("/search")
    public ResponseEntity<Page<HotelPriceDto>> searchHotels(@RequestBody HotelSearchRequestDto hotelSearchRequestDto){

        var page = inventoryService.searchHotels(hotelSearchRequestDto);
        return ResponseEntity.ok(page);
    }


    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable Long hotelId){
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
    }








}
