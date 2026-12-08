package org.sush.factory_method.export;

public class CollegeExcelFile implements ExportFile{

    @Override
    public void prepare() {
        System.out.println("College excel file...............................");
    }
}
