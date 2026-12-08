package org.sush.factory_method.export;

import org.sush.factory_method.export.factory.CollegeExportFactory;
import org.sush.factory_method.export.factory.ExportFactory;
import org.sush.factory_method.export.factory.SchoolExportFactory;

public class Main {

    static void main (String[] args) {

        ExportFactory exportFactory;
        String exportType = "SCHOOL";

        if(exportType.equals("SCHOOL")) {
            exportFactory = new SchoolExportFactory();
        } else if (exportType.equals("COLLEGE")) {
            exportFactory = new CollegeExportFactory();
        } else throw new RuntimeException("Invalid export type");


        ExportFile exportFile = exportFactory.exportFile("SCHOOL_CSV");
        exportFile.prepare();
    }
}
