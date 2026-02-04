package com.coding.airBnbApp.Strategy;

import com.coding.airBnbApp.Entity.Inventory;

import java.math.BigDecimal;

public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);

}
