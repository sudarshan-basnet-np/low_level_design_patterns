package org.sush.simple_factory.import_file;

public class ExcelImport implements ImportFile{

    @Override
    public void importFile() {
        System.out.println("Excel import successfully");
    }
}
