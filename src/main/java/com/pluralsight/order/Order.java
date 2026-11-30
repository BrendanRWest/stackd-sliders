package com.pluralsight.order;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    private List<Item> items;

    public Order(){

    }

    public void addItem(Item item){

    }

    public boolean isEmpty(){

    }

    public List<Item> getItems(){

    }

    public BigDecimal getTotal(){

    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                '}';
    }
}
