package org.sush.simple_factory;

public class Main {

    static void main(String[] args) {

        String type = "Simple";

        BurgerFactory burgerFactory = new BurgerFactory();
        Burger burger = burgerFactory.getBurger(type);
        burger.prepare();

    }
}
