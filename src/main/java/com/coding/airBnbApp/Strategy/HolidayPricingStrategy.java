package com.coding.airBnbApp.Strategy;

import com.coding.airBnbApp.Entity.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class HolidayPricingStrategy implements PricingStrategy{

    private final PricingStrategy wrappedPricingStrategy;


    @Override
    public BigDecimal calculatePrice(Inventory inventory) {
        BigDecimal price = wrappedPricingStrategy.calculatePrice(inventory);
        boolean isTodayHoliday = true; // call an api
        if(isTodayHoliday){
            price = price.multiply(BigDecimal.valueOf(1.25));
        }
        return price;
    }
}
