package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {

    public static String getCellData(
            String path,
            String sheetName,
            int row,
            int column) {

        String value = "";

        try {

            FileInputStream file = new FileInputStream(path);

            Workbook workbook = WorkbookFactory.create(file);

            Sheet sheet = workbook.getSheet(sheetName);

            Cell cell = sheet.getRow(row).getCell(column);

            value = cell.toString();

            workbook.close();
            file.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return value;
    }
}