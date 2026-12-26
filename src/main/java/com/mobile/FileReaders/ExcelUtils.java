package com.mobile.FileReaders;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

 /*   what is the difference between "Workbook wb = WorkbookFactory.create(fis);
    Sheet sh = wb.getSheet(sheetName);" and "XSSFWorkbook wb=new XSSFWorkbook(fis);
    XSSFSheet s=wb.getSheet("Sheet1");"

    Both examples open an Excel workbook and get a worksheet. The main differences are generality and
    file format:
    - WorkbookFactory.create(fis) returns Apache POI’s general Workbook interface. It can detect and open
    both .xlsx and older .xls files.
    - new XSSFWorkbook(fis) specifically opens .xlsx files and returns the XSSF implementation.
    - Sheet is the general worksheet interface; XSSFSheet is the .xlsx-specific type.
    - The first example uses a variable sheetName; the second looks up the literal name "Sheet1".
    Use WorkbookFactory when your code should work with either Excel format. Use XSSFWorkbook when you know
    the file is .xlsx and need XSSF-specific features.
    */

    private static String filePath = ".//src//test//resources//TestData//testData.xlsx";

    public static String ReadeExcelFile(String sheetName) throws IOException {

        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);

        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        FormulaEvaluator er = wb.getCreationHelper().createFormulaEvaluator();
        DataFormatter fr = new DataFormatter();

        for (Row row : sh) {
            for (Cell cell : row) {
                switch (cell.getCellType()) {
                    case STRING:
                        String value = cell.getStringCellValue();
                        System.out.print(value);
                        break;

                    case NUMERIC:
                        if (DateUtil.isCellDateFormatted(cell)) {
                            LocalDateTime dateValue = cell.getLocalDateTimeCellValue();
                            System.out.print(dateValue.format(df) + " | ");
                        } else {
                            double numericValue = cell.getNumericCellValue();
                            System.out.print(numericValue + " | ");
                        }
                        break;

                    case BOOLEAN:
                        boolean booleanValue = cell.getBooleanCellValue();
                        System.out.print(booleanValue + " | ");
                        break;

                    case FORMULA:
                        String formulaValue = fr.formatCellValue(cell, er);
                        System.out.print(formulaValue + " | ");
                        break;

                    case BLANK:
                        System.out.print("BLANK | ");
                        break;

                    case ERROR:
                        System.out.print("ERROR | ");
                        break;

                    default:
                        System.out.print("UNKNOWN | ");
                        break;
                }
            }

        }
        return filePath;
    }
}







