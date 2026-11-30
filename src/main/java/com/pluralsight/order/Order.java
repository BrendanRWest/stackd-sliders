package com.pluralsight.order;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items;

    public Order(){
        this.items = new ArrayList<>();
    }

    public void addItem(Item item){
        items.add(item);
    }

    public boolean isEmpty(){

        if(items.isEmpty()){
            return true;
        } else {
            return false;
        }
    }

    public List<Item> getItems(){
        return items;
    }

    public BigDecimal getTotal(){

        BigDecimal total = BigDecimal.ZERO;
        for (Item item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    @Override
    public String toString() {
        return "Current Order: " +
                items;
    }
}
