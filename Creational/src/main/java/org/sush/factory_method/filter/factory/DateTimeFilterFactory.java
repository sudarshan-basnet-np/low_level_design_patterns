package org.sush.factory_method.filter.factory;

import org.sush.factory_method.filter.DateTimeFilter;
import org.sush.factory_method.filter.Filter;

public class DateTimeFilterFactory extends FilterFactory {

    @Override
    public Filter getFilter() {
        return new DateTimeFilter();
    }
}
