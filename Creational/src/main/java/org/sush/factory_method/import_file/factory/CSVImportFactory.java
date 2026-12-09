package org.sush.factory_method.import_file.factory;

import org.sush.factory_method.import_file.CollegeCsvFile;
import org.sush.factory_method.import_file.ImportFile;
import org.sush.factory_method.import_file.StudentCsvFile;

public class CSVImportFactory extends ImportFactory{

    @Override
    public ImportFile getFile(String fileType) {
        return switch (fileType) {
            case "COLLEGE_CSV" -> new CollegeCsvFile();
            case "STUDENT_CSV" -> new StudentCsvFile();
            default -> throw new RuntimeException("Invalid File type...............");
        };
    }
}
