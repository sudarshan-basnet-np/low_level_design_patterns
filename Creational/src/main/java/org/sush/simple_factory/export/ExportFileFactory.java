package org.sush.simple_factory.export;

public class ExportFileFactory {

    public ExportFile exportFile(String type) {

        return switch (type) {
            case "CSV" -> new CSVFile();
            case "PDF" -> new PdfFile();
            case "EXCEL" -> new ExcelFile();
            default -> throw new RuntimeException("File type not found " + type );
        };

    }
}
