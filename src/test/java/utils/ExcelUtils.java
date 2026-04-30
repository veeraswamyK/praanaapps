package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelUtils {

    public static Map<String, String> getRowData(
            String filePath,
            String type)
            throws Exception {

        Map<String, String> data =
                new HashMap<>();

        FileInputStream fis =
                new FileInputStream(filePath);

        Workbook wb =
                new XSSFWorkbook(fis);

        Sheet sheet =
                wb.getSheet("Vitals");

        Row header =
                sheet.getRow(0);

        int lastRow =
                sheet.getLastRowNum();

        for (int i = 1; i <= lastRow; i++) {

            Row row =
                    sheet.getRow(i);

            if (row == null) {
                continue;
            }

            String rowType =
                    getCellValue(
                            row.getCell(0)
                    );

            if (rowType.equalsIgnoreCase(type)) {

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

        wb.close();
        fis.close();

        return data;
    }

    static String getCellValue(
            Cell cell) {

        if (cell == null) {
            return "";
        }

        switch (
                cell.getCellType()
        ) {

            case STRING:
                return cell
                        .getStringCellValue()
                        .trim();

            case NUMERIC:

                double val =
                        cell
                                .getNumericCellValue();

                if (val ==
                        Math.floor(val)) {

                    return String.valueOf(
                            (long) val
                    );
                }

                return String.valueOf(
                        val
                );

            case BOOLEAN:
                return String.valueOf(
                        cell
                                .getBooleanCellValue()
                );

            default:
                return "";
        }
    }
}