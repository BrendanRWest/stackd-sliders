package com.pluralsight.order.toppings;

import java.math.BigDecimal;

public abstract class Topping {

    private String name;

    public Topping(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract BigDecimal getPrice(int numOfSliders);

    @Override
    public String toString() {
        return name;
    }
}
