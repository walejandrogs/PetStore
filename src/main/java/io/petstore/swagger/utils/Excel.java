package io.petstore.swagger.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Excel {

    public static String readByHeader(String filePath, String sheetName, int rowNum, String headerName) {
        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) return null;

            // 1. Buscar la columna por el encabezado (Fila 0)
            Row headerRow = sheet.getRow(0);
            int colNum = -1;
            for (Cell cell : headerRow) {
                if (cell.getStringCellValue().equalsIgnoreCase(headerName)) {
                    colNum = cell.getColumnIndex();
                    break;
                }
            }

            if (colNum == -1) {
                throw new RuntimeException("No se encontró el encabezado: " + headerName);
            }

            // 2. Leer la celda en la fila solicitada y la columna encontrada
            Row row = sheet.getRow(rowNum);
            if (row == null) return "";

            Cell cell = row.getCell(colNum);
            DataFormatter formatter = new DataFormatter();
            return (cell == null) ? "" : formatter.formatCellValue(cell);

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}