package org.sush.factory_method.export;

public class SchoolCSVFile implements ExportFile{

    @Override
    public void prepare() {
        System.out.println("School csv file..................................");
    }
}
