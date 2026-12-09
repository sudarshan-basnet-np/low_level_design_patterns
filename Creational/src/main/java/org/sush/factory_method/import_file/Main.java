package org.sush.factory_method.import_file;

import org.sush.factory_method.import_file.factory.CSVImportFactory;
import org.sush.factory_method.import_file.factory.ExcelImportFactory;
import org.sush.factory_method.import_file.factory.ImportFactory;

public class Main {

    static void main(String[] args) {

        ImportFactory importFactory;
        String fileType = "CSV";
        String file = "STUDENT_CSV";

        if(fileType.equals("CSV")){
            importFactory = new CSVImportFactory();
        } else if(fileType.equals("EXCEL")){
            importFactory = new ExcelImportFactory();
        } else throw new RuntimeException("Invalid file Type");


        ImportFile importFile = importFactory.getFile(file);
        importFile.prepare();

    }
}
