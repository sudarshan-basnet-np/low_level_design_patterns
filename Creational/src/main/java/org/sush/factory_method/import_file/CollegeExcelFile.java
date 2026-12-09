package org.sush.factory_method.import_file;

public class CollegeExcelFile implements ImportFile{
    @Override
    public void prepare() {
        System.out.println("Importing College Excel File..................................");
    }
}
