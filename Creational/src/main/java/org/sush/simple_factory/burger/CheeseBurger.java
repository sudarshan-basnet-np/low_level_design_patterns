package org.sush.simple_factory.burger;

public class CheeseBurger implements Burger {

    @Override
    public void prepare() {
        System.out.println("Cheese Burger");

    }
}
