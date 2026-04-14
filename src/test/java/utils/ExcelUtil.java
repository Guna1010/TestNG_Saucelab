package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    public static String getCellData(String path, String sheetName, int rowNum, int colNum) {

        try {
            FileInputStream fis = new FileInputStream(path);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                System.out.println("Sheet not found!");
                return null;
            }

            Row row = sheet.getRow(rowNum);
            if (row == null) {
                System.out.println("Row not found!");
                return null;
            }

            Cell cell = row.getCell(colNum);
            if (cell == null) {
                System.out.println("Cell not found!");
                return null;
            }

            DataFormatter formatter = new DataFormatter();
            String data = formatter.formatCellValue(cell);

            workbook.close();
            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}