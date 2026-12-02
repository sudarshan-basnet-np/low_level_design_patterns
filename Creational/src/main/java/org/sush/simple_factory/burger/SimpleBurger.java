package org.sush.simple_factory.burger;

public class SimpleBurger implements Burger {

    @Override
    public void prepare() {
        System.out.println("Simple Burger");
    }
}
