package org.sush.simple_factory.export;

public class ExcelFile implements ExportFile{
    @Override
    public void prepare() {
        System.out.println("Excel File Export Successfully");
    }
}
