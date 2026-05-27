package com.redrose.toppings;

import com.redrose.icecream.IceCream;

public class ChocolateSticksDecorator extends IceCreamDecorator {

    public ChocolateSticksDecorator(IceCream iceCream) {
        super(iceCream);
    }

    @Override
    public String getDescription() {
        return wrappedIceCream.getDescription() + " + chocolate sticks";
    }

    @Override
    public double getPrice() {
        return wrappedIceCream.getPrice() + 0.40;
    }
}
