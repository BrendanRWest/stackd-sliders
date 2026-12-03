package com.pluralsight.order.toppings;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping{

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(int numOfSliders) {
        if(numOfSliders == 1){
            if(isExtra()){
                return new BigDecimal("1.05");
            } else {
                return new BigDecimal("0.75");
            }
        } else if(numOfSliders == 2){
            if(isExtra()){
                return new BigDecimal("2.10");
            } else {
                return new BigDecimal("1.50");
            }
        } else {
            if(isExtra()){
                return new BigDecimal("3.15");
            } else{
                return new BigDecimal("2.25");
            }
        }
    }
}
