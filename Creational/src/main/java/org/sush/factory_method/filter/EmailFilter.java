package org.sush.factory_method.filter;

public class EmailFilter implements Filter {
    @Override
    public void prepare() {
        System.out.println("Email filter..................");
    }
}
