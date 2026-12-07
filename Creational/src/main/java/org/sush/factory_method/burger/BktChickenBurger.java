package org.sush.factory_method.burger;

public class BktChickenBurger implements Burger {

    @Override
    public void prepare() {
        System.out.println("Bkt Chicken Burger");
    }
}
