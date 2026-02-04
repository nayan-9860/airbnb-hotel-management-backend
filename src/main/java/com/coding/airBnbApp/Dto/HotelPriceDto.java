package com.coding.airBnbApp.Dto;

import com.coding.airBnbApp.Entity.Hotel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HotelPriceDto {
    private Hotel hotel;
    private Double price;

}
