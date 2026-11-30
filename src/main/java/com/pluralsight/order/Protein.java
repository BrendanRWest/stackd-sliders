package com.pluralsight.order;

import java.math.BigDecimal;

public class Protein extends PremiumTopping{

    public Protein(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(int numOfSliders) {
        return null;
    }
}
