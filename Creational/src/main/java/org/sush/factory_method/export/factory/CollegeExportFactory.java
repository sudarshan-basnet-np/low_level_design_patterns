package org.sush.factory_method.export.factory;

import org.sush.factory_method.export.CollegeCSVFile;
import org.sush.factory_method.export.CollegeExcelFile;
import org.sush.factory_method.export.ExportFile;

public class CollegeExportFactory extends ExportFactory{

    @Override
    public ExportFile exportFile(String fileType) {
        return switch (fileType) {
            case "COLLEGE_CSV" -> new CollegeCSVFile();
            case "COLLEGE_EXCEL" -> new CollegeExcelFile();
            default -> throw new RuntimeException("Invalid file type " + fileType);
        };
    }
}
