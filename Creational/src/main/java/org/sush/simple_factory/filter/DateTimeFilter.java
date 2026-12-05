package org.sush.simple_factory.filter;

public class DateTimeFilter implements Filter{

    @Override
    public void applyFilter() {
        System.out.println("Filter by date and time");
    }
}
