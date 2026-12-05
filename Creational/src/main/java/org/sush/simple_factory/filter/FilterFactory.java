package org.sush.simple_factory.filter;

public class FilterFactory {

    Filter createFilter(String type) {

        return switch (type) {
          case "DATETIME" -> new DateTimeFilter();
          case "EMAIL" -> new EmailFilter();
          case "NAME" -> new NameFilter();
            default -> throw new RuntimeException("Invalid filter type " + type);
        };
    }
}
