package com.redrose.shop;

import com.redrose.icecream.IceCream;
import com.redrose.icecream.IceCreamFactory;

public class IceCreamShop {

    private static IceCreamShop instance;
    private final IceCreamFactory factory;

    private IceCreamShop() {
        this.factory = new IceCreamFactory();
    }

    public static IceCreamShop getInstance() {
        if (instance == null) {
            instance = new IceCreamShop();
        }
        return instance;
    }

    public IceCream orderIceCream(String flavor) {
        System.out.println("Order received for: " + flavor);
        return factory.createIceCream(flavor);
    }
}
