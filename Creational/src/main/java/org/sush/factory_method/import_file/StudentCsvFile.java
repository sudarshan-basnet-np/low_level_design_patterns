package org.sush.factory_method.import_file;

public class StudentCsvFile implements ImportFile{

    @Override
    public void prepare() {
        System.out.println("Importing Student CSV file...............................");
    }
}
