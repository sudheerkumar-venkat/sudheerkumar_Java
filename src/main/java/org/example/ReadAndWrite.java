package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.nio.file.*;
import java.util.List;

public class ReadAndWrite {
    public static void main(String[] args) {
        String inputPath = "D:/Study Java/Scanner Text file.txt.txt";
        String outputPath = "D:/Study Java/output.xlsx";

        try {
            List<String> lines = Files.readAllLines(Paths.get(inputPath));
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Sheet1");

            int rowNum = 0;
            for (String line : lines) {
                Row row = sheet.createRow(rowNum++);
                Cell cell = row.createCell(0);
                cell.setCellValue(line);
            }

            try (FileOutputStream fos = new FileOutputStream(outputPath)) {
                workbook.write(fos);
            }
            workbook.close();
            System.out.println("Data written to Excel file successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}