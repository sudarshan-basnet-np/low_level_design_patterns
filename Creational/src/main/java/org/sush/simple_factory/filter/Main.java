package org.sush.simple_factory.filter;

public class Main {

    static void main(String[] args) {
        String filterType = "EMAIL";
        FilterFactory filterFactory = new FilterFactory();
        Filter filter = filterFactory.createFilter(filterType);
        filter.applyFilter();
    }
}
