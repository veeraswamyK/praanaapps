package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class CompanionExcelUtils {

    private static final String SHEET_NAME = "Users";

    public static void saveUser(
            String filePath,
            String mobile,
            String firstName,
            String lastName,
            String status
    ) throws Exception {

        File file = new File(filePath);

        Workbook workbook;
        Sheet sheet;

        if (file.exists()) {

            FileInputStream fis =
                    new FileInputStream(file);

            workbook =
                    new XSSFWorkbook(fis);

            sheet =
                    workbook.getSheet(SHEET_NAME);

            if (sheet == null) {
                sheet =
                        workbook.createSheet(SHEET_NAME);
                createHeader(sheet);
            }

            fis.close();

        } else {

            workbook =
                    new XSSFWorkbook();

            sheet =
                    workbook.createSheet(SHEET_NAME);

            createHeader(sheet);
        }

        int rowNum =
                sheet.getLastRowNum() + 1;

        Row row =
                sheet.createRow(rowNum);

        row.createCell(0).setCellValue(mobile);
        row.createCell(1).setCellValue(firstName);
        row.createCell(2).setCellValue(lastName);
        row.createCell(3).setCellValue(status);
        row.createCell(4).setCellValue(getTimeStamp());

        FileOutputStream fos =
                new FileOutputStream(filePath);

        workbook.write(fos);

        fos.close();
        workbook.close();
    }

    public static Map<String, String> getLatestCreatedUser(
            String filePath
    ) throws Exception {

        Map<String, String> data =
                new HashMap<>();

        FileInputStream fis =
                new FileInputStream(filePath);

        Workbook workbook =
                new XSSFWorkbook(fis);

        Sheet sheet =
                workbook.getSheet(SHEET_NAME);

        if (sheet == null ||
                sheet.getLastRowNum() == 0) {

            workbook.close();
            fis.close();

            throw new RuntimeException(
                    "No users found in Excel sheet"
            );
        }

        Row header =
                sheet.getRow(0);

        Row lastRow =
                sheet.getRow(
                        sheet.getLastRowNum()
                );

        for (int i = 0;
             i < header.getLastCellNum();
             i++) {

            String key =
                    getCellValue(
                            header.getCell(i)
                    );

            String value =
                    getCellValue(
                            lastRow.getCell(i)
                    );

            data.put(key, value);
        }

        workbook.close();
        fis.close();

        return data;
    }

    public static Map<String, String> getUserByStatus(
            String filePath,
            String expectedStatus
    ) throws Exception {

        Map<String, String> data =
                new HashMap<>();

        FileInputStream fis =
                new FileInputStream(filePath);

        Workbook workbook =
                new XSSFWorkbook(fis);

        Sheet sheet =
                workbook.getSheet(SHEET_NAME);

        Row header =
                sheet.getRow(0);

        for (int i = 1;
             i <= sheet.getLastRowNum();
             i++) {

            Row row =
                    sheet.getRow(i);

            String status =
                    getCellValue(
                            row.getCell(3)
                    );

            if (status.equalsIgnoreCase(
                    expectedStatus)) {

                for (int j = 0;
                     j < header.getLastCellNum();
                     j++) {

                    String key =
                            getCellValue(
                                    header.getCell(j)
                            );

                    String value =
                            getCellValue(
                                    row.getCell(j)
                            );

                    data.put(key, value);
                }

                break;
            }
        }

        workbook.close();
        fis.close();

        return data;
    }

    private static void createHeader(
            Sheet sheet
    ) {

        Row header =
                sheet.createRow(0);

        header.createCell(0)
                .setCellValue("Mobile");

        header.createCell(1)
                .setCellValue("FirstName");

        header.createCell(2)
                .setCellValue("LastName");

        header.createCell(3)
                .setCellValue("Status");

        header.createCell(4)
                .setCellValue("CreatedOn");
    }

    static String getTimeStamp() {

        return LocalDateTime.now()
                .format(
                        DateTimeFormatter.ofPattern(
                                "yyyy-MM-dd HH:mm:ss"
                        )
                );
    }

    private static String getCellValue(
            Cell cell
    ) {

        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {

            case STRING:
                return cell
                        .getStringCellValue()
                        .trim();

            case NUMERIC:

                double val =
                        cell.getNumericCellValue();

                if (val ==
                        Math.floor(val)) {

                    return String.valueOf(
                            (long) val
                    );
                }

                return String.valueOf(val);

            case BOOLEAN:
                return String.valueOf(
                        cell.getBooleanCellValue()
                );

            default:
                return "";
        }
    }
}