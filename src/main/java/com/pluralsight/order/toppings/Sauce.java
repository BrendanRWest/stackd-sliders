package com.pluralsight.order.toppings;

import java.math.BigDecimal;

public class Sauce extends Topping{

    public Sauce(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(int numOfSliders) {
        return BigDecimal.ZERO;
    }
}
