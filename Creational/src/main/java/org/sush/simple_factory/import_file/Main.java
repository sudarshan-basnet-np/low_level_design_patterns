package org.sush.simple_factory.import_file;

public class Main {

    static void main(String[] args) {

        String fileType = "CSV";

        ImportFactory importFactory = new ImportFactory();
        ImportFile file = importFactory.getFile(fileType);

        file.importFile();

    }
}
