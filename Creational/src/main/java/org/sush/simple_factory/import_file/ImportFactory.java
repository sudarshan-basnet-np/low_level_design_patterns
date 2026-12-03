package org.sush.simple_factory.import_file;

public class ImportFactory {

    public ImportFile getFile(String type) {

        return switch (type) {
            case "CSV" -> new CSVImport();
            case "EXCEL" -> new ExcelImport();
            default -> throw new RuntimeException("Invalid file type: " + type);
        };
    }

}
