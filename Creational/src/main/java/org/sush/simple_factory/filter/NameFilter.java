package org.sush.simple_factory.filter;

public class NameFilter implements Filter{

    @Override
    public void applyFilter() {
        System.out.println("Filter by Name");
    }
}
