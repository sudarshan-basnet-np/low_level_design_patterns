package org.sush.factory_method.burger;

public class KtmChickenBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Ktm Chicken Burger");
    }
}
