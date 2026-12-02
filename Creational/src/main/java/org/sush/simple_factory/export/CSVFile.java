package org.sush.simple_factory.export;

public class CSVFile implements ExportFile{

    @Override
    public void exportFile() {
        System.out.println("CSV file export successfully");
    }
}
