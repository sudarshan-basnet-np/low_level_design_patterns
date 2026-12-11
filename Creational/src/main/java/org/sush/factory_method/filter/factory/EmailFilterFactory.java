package org.sush.factory_method.filter.factory;

import org.sush.factory_method.filter.EmailFilter;
import org.sush.factory_method.filter.Filter;

public class EmailFilterFactory extends FilterFactory {

    @Override
    public Filter getFilter() {
        return new EmailFilter();
    }
}
