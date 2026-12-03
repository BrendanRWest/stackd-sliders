package com.pluralsight.order.toppings;

import java.math.BigDecimal;

public class RegularTopping extends Topping{

    public RegularTopping(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(int numOfSliders) {
        return BigDecimal.ZERO;
    }
}
