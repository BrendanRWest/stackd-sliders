package com.pluralsight.order.toppings;

public abstract class PremiumTopping extends Topping{

    private boolean extra;

    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public String toString() {
        String result = super.toString();
        if (extra) {
            result += " (Extra)";
        }
        return result;
    }
}
