package com.pluralsight.order.toppings;

import java.math.BigDecimal;

public class Protein extends PremiumTopping{

    public Protein(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(int numOfSliders) {
        if(numOfSliders == 1){
            if(isExtra()){
                return new BigDecimal("1.50");
            } else {
                return new BigDecimal("1.00");
            }
        } else if(numOfSliders == 2){
            if(isExtra()){
                return new BigDecimal("3.00");
            } else {
                return new BigDecimal("2.00");
            }
        } else {
            if(isExtra()){
                return new BigDecimal("4.50");
            } else{
                return new BigDecimal("3.00");
            }
        }
    }
}
