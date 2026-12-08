package org.sush.factory_method.export;

public class CollegeCSVFile implements ExportFile{

    @Override
    public void prepare() {
        System.out.println("College csv file..................");
    }
}
