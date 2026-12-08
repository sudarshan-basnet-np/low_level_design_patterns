package org.sush.factory_method.export.factory;

import org.sush.factory_method.export.ExportFile;
import org.sush.factory_method.export.SchoolCSVFile;
import org.sush.factory_method.export.SchoolExcelFile;

public class SchoolExportFactory extends ExportFactory {

    @Override
    public ExportFile exportFile(String fileType) {
        return switch (fileType)  {
          case "SCHOOL_CSV" -> new SchoolCSVFile();
          case "SCHOOL_EXCEL" -> new SchoolExcelFile();
            default -> throw new RuntimeException("Invalid file type " + fileType);
        };
    }
}
