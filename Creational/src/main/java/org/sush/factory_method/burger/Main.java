package org.sush.factory_method.burger;

import org.sush.factory_method.burger.factory.BktBurgerFactory;
import org.sush.factory_method.burger.factory.BurgerFactory;
import org.sush.factory_method.burger.factory.KathmanduBurgerFactory;

public class Main {

    static void main (String[] args) {

        BurgerFactory factory;

        String location = "KTM";
        String type = "KTM_CHICKEN";

        if(location.equals("KTM")) {
            factory = new KathmanduBurgerFactory();
        } else if (location.equals("BKT")) {
            factory = new BktBurgerFactory();
        } else
            throw new RuntimeException("Invalid Location");

        Burger burger = factory.createBurger(type);
        burger.prepare();


    }
}
