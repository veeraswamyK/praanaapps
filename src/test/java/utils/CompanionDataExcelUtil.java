package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.*;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static utils.CompanionExcelUtils.getTimeStamp;
import static utils.ExcelUtils.getCellValue;

public class CompanionDataExcelUtil {

    public static void saveOrUpdateUser(
            String filePath,
            String mobile,
            String firstName,
            String lastName,
            String status) throws Exception {

        FileInputStream fis =
                new FileInputStream(filePath);

        Workbook wb =
                new XSSFWorkbook(fis);

        Sheet sheet =
                wb.getSheet("Users");

        boolean found = false;
        Row row = null;

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row current = sheet.getRow(i);

            String existingMobile =
                    getCellValue(current.getCell(0));

            if (existingMobile.equals(mobile)) {
                row = current;
                found = true;
                break;
            }
        }

        if (!found) {
            row = sheet.createRow(
                    sheet.getLastRowNum() + 1);
        }

        row.createCell(0).setCellValue(mobile);
        row.createCell(1).setCellValue(firstName);
        row.createCell(2).setCellValue(lastName);
        row.createCell(3).setCellValue(status);
        row.createCell(4).setCellValue(getTimeStamp());

        fis.close();

        FileOutputStream fos =
                new FileOutputStream(filePath);

        wb.write(fos);

        fos.close();
        wb.close();
    }
}