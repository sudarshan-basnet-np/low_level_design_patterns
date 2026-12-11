package org.sush.factory_method.filter;

import org.sush.factory_method.filter.factory.DateTimeFilterFactory;
import org.sush.factory_method.filter.factory.EmailFilterFactory;
import org.sush.factory_method.filter.factory.FilterFactory;

public class Main {

    static void main(String[] args) {

        FilterFactory filterFactory;
    /*    String filterType= "DATE";*/
        String filterType="EMAIL";

        if(filterType.equals("DATE")) {
            filterFactory = new DateTimeFilterFactory();
        }else if(filterType.equals("EMAIL")) {
            filterFactory = new EmailFilterFactory();
        } else throw new RuntimeException("Invalid filter type");

        Filter filter = filterFactory.getFilter();
        filter.prepare();

    }
}
