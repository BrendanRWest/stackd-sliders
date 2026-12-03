package com.pluralsight.order;

import com.pluralsight.order.toppings.*;

public class SignatureBurger extends Burger {

    public SignatureBurger(int numOfSliders, String bunType, String protein) {
        super(numOfSliders, bunType);

        addTopping(new Protein(protein, false));
        addTopping(new Cheese("American", false));

        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomato"));
        addTopping(new RegularTopping("Pickles"));

        addTopping(new Sauce("Ketchup"));
        addTopping(new Sauce("Mustard"));
    }
}
