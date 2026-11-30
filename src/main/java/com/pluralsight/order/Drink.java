package com.pluralsight.order;

import java.math.BigDecimal;

public class Drink implements Item{

    private String size;
    private String typeOfDrink;

    public Drink(String size, String typeOfDrink) {
        this.size = size;
        this.typeOfDrink = typeOfDrink;
    }

    public String getSize() {
        return size;
    }

    public String getTypeOfDrink() {
        return typeOfDrink;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }

    @Override
    public String toString() {
        return "Drink{" +
                "size='" + size + '\'' +
                ", typeOfDrink='" + typeOfDrink + '\'' +
                '}';
    }
}
