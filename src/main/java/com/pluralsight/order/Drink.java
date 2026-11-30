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
        if(typeOfDrink.equalsIgnoreCase("Beer") ||
        typeOfDrink.equalsIgnoreCase("Cocktail")){
            if(size.equalsIgnoreCase("small")){
                return new BigDecimal("5.00");
            } else if(size.equalsIgnoreCase("medium")){
                return new BigDecimal("6.50");
            } else{
                return new BigDecimal("8.50");
            }
        } else {
            if(size.equalsIgnoreCase("small")){
                return new BigDecimal("2.00");
            } else if(size.equalsIgnoreCase("medium")){
                return new BigDecimal("2.50");
            } else{
                return new BigDecimal("3.00");
            }
        }
    }

    @Override
    public String toString() {
        return "Drink{" +
                "size='" + size + '\'' +
                ", typeOfDrink='" + typeOfDrink + '\'' +
                '}';
    }
}
