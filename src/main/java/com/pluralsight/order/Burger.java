package com.pluralsight.order;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Burger implements Item{

    private int numOfSliders;
    private String bunType;
    private boolean wellDone;
    private List<Topping> toppings;

    public Burger(int numOfSliders, String bunType) {
        this.numOfSliders = numOfSliders;
        this.bunType = bunType;
        this.toppings = new ArrayList<>();
    }

    public int getNumOfSliders() {
        return numOfSliders;
    }

    public String getBunType() {
        return bunType;
    }

    public boolean isWellDone() {
        return wellDone;
    }

    public void setWellDone(boolean wellDone) {
        this.wellDone = wellDone;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = BigDecimal.ZERO;

        if(numOfSliders == 1){
            total = new BigDecimal("4.50");
        } else if(numOfSliders == 2){
            total = new BigDecimal("7.50");
        } else if(numOfSliders == 3){
            total = new BigDecimal("9.50");
        }

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(numOfSliders));
        }
        return total;
    }

    @Override
    public String toString() {
        return "Burger{" +
                "numOfSliders=" + numOfSliders +
                ", bunType='" + bunType + '\'' +
                ", wellDone=" + wellDone +
                ", toppings=" + toppings +
                '}';
    }
}
