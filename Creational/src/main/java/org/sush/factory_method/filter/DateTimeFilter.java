package org.sush.factory_method.filter;

public class DateTimeFilter implements Filter{


    @Override
    public void prepare() {
        System.out.println("Filter by date and time........................");
    }
}
