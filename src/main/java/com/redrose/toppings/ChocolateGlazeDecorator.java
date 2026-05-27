package com.redrose.toppings;

import com.redrose.icecream.IceCream;

public class ChocolateGlazeDecorator extends IceCreamDecorator {

    public ChocolateGlazeDecorator(IceCream iceCream) {
        super(iceCream);
    }

    @Override
    public String getDescription() {
        return wrappedIceCream.getDescription() + " + chocolate glaze";
    }

    @Override
    public double getPrice() {
        return wrappedIceCream.getPrice() + 0.50;
    }
}
