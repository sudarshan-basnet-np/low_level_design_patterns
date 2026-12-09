package org.sush.factory_method.import_file;

public class CollegeCsvFile implements ImportFile{

    @Override
    public void prepare() {
        System.out.println("Importing College CSV file.....................");
    }
}
