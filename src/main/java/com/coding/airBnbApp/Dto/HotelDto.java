package com.coding.airBnbApp.Dto;

import com.coding.airBnbApp.Entity.HotelContactInfo;
import lombok.Data;

@Data
public class HotelDto {

    private Long id;
    private String name;
    private String city;
    private String[] photos;
    private String [] amenities;
    private HotelContactInfo ContactInfo;
    private Boolean active;
}
