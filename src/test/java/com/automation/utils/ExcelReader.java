package com.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ExcelReader {
    
    public static Map<String, String> getData(String filePath, String sheetName, int rowIndex) throws IOException {
        Map<String, String> data = new HashMap<>();
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        Row headerRow = sheet.getRow(0); // Header row
        Row dataRow = sheet.getRow(rowIndex); // The data row we want

        // DataFormatter ensures numbers (10) don't become decimals (10.0)
        DataFormatter formatter = new DataFormatter(); 

        for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
            String key = headerRow.getCell(i).getStringCellValue();
            
            // This line fixes your error by formatting everything as simple text
            String value = formatter.formatCellValue(dataRow.getCell(i)); 
            
            data.put(key, value);
        }

        workbook.close();
        fis.close();
        return data;
    }
}