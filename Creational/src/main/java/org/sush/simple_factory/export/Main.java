package org.sush.simple_factory.export;

public class Main {

    static void main( String[] args) {

        String file = "PDF";
        ExportFileFactory fileFactory = new ExportFileFactory();
        ExportFile exportFile = fileFactory.exportFile(file);
        exportFile.exportFile();
    }
}
