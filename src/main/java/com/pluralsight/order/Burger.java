package com.pluralsight.order;

import com.pluralsight.order.toppings.*;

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


    public void removeTopping(int i) {
        toppings.remove(i);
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
        String burgerType = "";

        switch (numOfSliders) {
            case 1:
                burgerType = "Single Slider";
                break;
            case 2:
                burgerType = "Double Sliders";
                break;
            case 3:
                burgerType = "Triple Sliders";
                break;
        }
        List<String> proteins = new ArrayList<>();
        List<String> cheeses = new ArrayList<>();
        List<String> regularToppings = new ArrayList<>();
        List<String> sauces = new ArrayList<>();

        for (Topping topping : toppings) {
            if (topping instanceof Protein) {
                proteins.add(topping.toString());
            } else if (topping instanceof Cheese) {
                cheeses.add(topping.toString());
            } else if (topping instanceof RegularTopping) {
                regularToppings.add(topping.toString());
            } else if (topping instanceof Sauce) {
                sauces.add(topping.toString());
            }
        }
        return String.format("%-32s $%6.2f%n" + "  Bun: %s%n" + "  Well Done: %s%n" + "  Protein: %s%n" +
                        "  Cheese: %s%n" + "  Toppings: %s%n" + "  Sauces: %s", burgerType,
                getPrice(), bunType, wellDone ? "Yes" : "No", String.join(", ", proteins),
                String.join(", ", cheeses), String.join(", ", regularToppings),
                String.join(", ", sauces)
        );
    }
}
