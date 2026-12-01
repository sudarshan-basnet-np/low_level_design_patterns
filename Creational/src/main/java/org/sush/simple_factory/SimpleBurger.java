package org.sush.simple_factory;

public class SimpleBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Simple Burger");
    }
}
