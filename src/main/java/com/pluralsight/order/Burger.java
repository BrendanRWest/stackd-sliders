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

    }

    @Override
    public BigDecimal getPrice() {
        return null;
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
