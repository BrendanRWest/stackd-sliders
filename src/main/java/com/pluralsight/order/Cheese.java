package com.pluralsight.order;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping{

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(int numOfSliders) {
        return null;
    }
}
