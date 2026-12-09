package org.sush.factory_method.import_file;

public class StudentExcelFile implements ImportFile{

    @Override
    public void prepare() {
        System.out.println("Importing Student Excel File.............................");
    }
}
