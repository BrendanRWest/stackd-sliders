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
        return null;
    }

    @Override
    public String toString() {
        return "Side{" +
                "sideType='" + sideType + '\'' +
                '}';
    }
}
