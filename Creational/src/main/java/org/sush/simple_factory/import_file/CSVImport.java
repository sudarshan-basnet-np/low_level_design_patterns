package org.sush.simple_factory.import_file;

public class CSVImport implements ImportFile{


    @Override
    public void importFile() {
        System.out.println("CSV import successfully");
    }
}
