package org.sush.simple_factory.export;

public class PdfFile implements ExportFile{


    @Override
    public void exportFile() {
        System.out.println("Pdf File Export successfully");
    }
}
