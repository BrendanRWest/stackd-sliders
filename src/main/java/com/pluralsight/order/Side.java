package com.pluralsight.order;

import java.math.BigDecimal;

public class Side implements Item{

    private String sideType;

    public Side(String sideType) {
        this.sideType = sideType;
    }

    public String getSideType() {
        return sideType;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("5.00");
    }

    @Override
    public String toString() {
        return String.format("%-32s $%6.2f",
                sideType,
                getPrice());
    }
}
