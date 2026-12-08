package org.sush.factory_method.export;

public class SchoolExcelFile implements ExportFile{

    @Override
    public void prepare() {
        System.out.println("School Excel file...........................");
    }
}
