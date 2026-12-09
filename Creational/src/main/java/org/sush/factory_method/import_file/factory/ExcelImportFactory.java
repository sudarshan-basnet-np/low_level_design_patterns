package org.sush.factory_method.import_file.factory;

import org.sush.factory_method.import_file.CollegeExcelFile;
import org.sush.factory_method.import_file.ImportFile;
import org.sush.factory_method.import_file.StudentExcelFile;

public class ExcelImportFactory extends ImportFactory{

    @Override
    public ImportFile getFile(String fileType) {
        return switch (fileType) {
            case "COLLEGE_EXCEL" -> new CollegeExcelFile();
            case "STUDENT_EXCEL" -> new StudentExcelFile();
            default -> throw new RuntimeException("Invalid filetype........................");
        };
    }
}
