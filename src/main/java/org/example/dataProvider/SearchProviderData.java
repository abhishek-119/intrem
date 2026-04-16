package org.example.dataProvider;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class SearchProviderData {
    public static Object[][] getSearchData(String filePath,String sheetName){
        try {
            FileInputStream fis = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getLastRowNum(); // e.g., 5 for rows 0–5
            int colCount = 4; // Fix 2: Only username (A) and password (B)
            Object[][] data = new Object[rowCount][colCount];

            // Fix 3: Use i <= rowCount to include the last row
            for (int i = 1; i <= rowCount; i++) {
                for (int j = 0; j < colCount; j++) {
                    XSSFCell cell = sheet.getRow(i).getCell(j);
                    data[i - 1][j] = (cell != null) ? cell.toString() : "";
                }
            }

            workbook.close();
            fis.close();
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String[] getFilterList(String filePath,String sheetName){
        try {
            FileInputStream fis = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getLastRowNum(); // e.g., 5 for rows 0–5
            String[] data = new String[rowCount-2];

            // Fix 3: Use i <= rowCount to include the last row
            for (int i = 3; i <= rowCount; i++) {
                    XSSFCell cell = sheet.getRow(i).getCell(1);
                    data[i - 3] = (cell != null) ? cell.toString() : "";

            }
            workbook.close();
            fis.close();
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
