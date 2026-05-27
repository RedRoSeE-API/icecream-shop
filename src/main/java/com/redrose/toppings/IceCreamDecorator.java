package com.redrose.toppings;

import com.redrose.icecream.IceCream;

public abstract class IceCreamDecorator implements IceCream {

    protected final IceCream wrappedIceCream;

    public IceCreamDecorator(IceCream iceCream) {
        this.wrappedIceCream = iceCream;
    }

    @Override
    public String getDescription() {
        return wrappedIceCream.getDescription();
    }

    @Override
    public double getPrice() {
        return wrappedIceCream.getPrice();
    }
}
