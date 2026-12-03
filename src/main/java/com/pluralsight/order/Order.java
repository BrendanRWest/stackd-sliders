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

    public void removeItem(int i) {
        items.remove(i);
    }

    public boolean isEmpty(){
        return items.isEmpty();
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

        StringBuilder orderSummary = new StringBuilder();

        orderSummary.append("ORDER SUMMARY\n");
        orderSummary.append("----------------------------------------\n");

        int count = 1;

        for (Item item : items) {

            orderSummary.append(String.format("%02d | ", count));
            orderSummary.append(item.toString());
            orderSummary.append("\n");
            orderSummary.append("----------------------------------------\n");

            count++;
        }

        orderSummary.append(String.format(
                "%-37s $%6.2f%n",
                "TOTAL",
                getTotal()
        ));

        return orderSummary.toString();
    }
}
