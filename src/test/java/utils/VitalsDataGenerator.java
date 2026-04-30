package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.*;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class VitalsDataGenerator {

    private static final Random r =
            new Random();

    public static String generateExcel()
            throws Exception {

        String stamp =
                LocalDateTime.now()
                        .format(
                                DateTimeFormatter.ofPattern(
                                        "yyyyMMdd_HHmmss"
                                )
                        );

        String folder =
                System.getProperty("user.dir")
                        + "/src/test/resources/testdata/generated/";

        new File(folder).mkdirs();

        String file =
                folder + "Vitals_" + stamp + ".xlsx";

        XSSFWorkbook wb =
                new XSSFWorkbook();

        XSSFSheet sheet =
                wb.createSheet("Vitals");

        String[] cols = {
                "Type",
                "Systolic",
                "Diastolic",
                "HeartRate",
                "BloodOxygen",
                "Weight",
                "Temperature",
                "BloodGlucose"
        };

        Row header =
                sheet.createRow(0);

        for (int i = 0; i < cols.length; i++) {
            header.createCell(i)
                    .setCellValue(cols[i]);
        }

        createPositiveRow(sheet,1);
        createNegativeHighRow(sheet,2);
        createNegativeLowRow(sheet,3);

        for (int i = 0; i < cols.length; i++) {
            sheet.autoSizeColumn(i);
        }

        FileOutputStream fos =
                new FileOutputStream(file);

        wb.write(fos);

        fos.close();
        wb.close();

        return file;
    }

    private static void createPositiveRow(
            XSSFSheet sheet,
            int rowNum) {

        Row row =
                sheet.createRow(rowNum);

        row.createCell(0)
                .setCellValue("Positive");

        row.createCell(1)
                .setCellValue(
                        randomInt(40,300)
                );

        row.createCell(2)
                .setCellValue(
                        randomInt(30,200)
                );

        row.createCell(3)
                .setCellValue(
                        randomInt(30,350)
                );

        row.createCell(4)
                .setCellValue(
                        randomInt(50,100)
                );

        row.createCell(5)
                .setCellValue(
                        randomInt(5,450)
                );

        row.createCell(6)
                .setCellValue(
                        randomDecimal(86,108)
                );

        row.createCell(7)
                .setCellValue(
                        randomInt(18,630)
                );
    }

    private static void createNegativeHighRow(
            XSSFSheet sheet,
            int rowNum) {

        Row row =
                sheet.createRow(rowNum);

        row.createCell(0)
                .setCellValue(
                        "NegativeHigh"
                );

        row.createCell(1)
                .setCellValue(
                        randomInt(301,500)
                );

        row.createCell(2)
                .setCellValue(
                        randomInt(201,400)
                );

        row.createCell(3)
                .setCellValue(
                        randomInt(351,500)
                );

        row.createCell(4)
                .setCellValue(
                        randomInt(101,200)
                );

        row.createCell(5)
                .setCellValue(
                        randomInt(451,700)
                );

        row.createCell(6)
                .setCellValue(
                        randomDecimal(
                                108.1,120
                        )
                );

        row.createCell(7)
                .setCellValue(
                        randomInt(631,900)
                );
    }

    private static void createNegativeLowRow(
            XSSFSheet sheet,
            int rowNum) {

        Row row =
                sheet.createRow(rowNum);

        row.createCell(0)
                .setCellValue(
                        "NegativeLow"
                );

        row.createCell(1).setCellValue(randomInt(1,39));

        row.createCell(2).setCellValue(randomInt(1,29));

        row.createCell(3).setCellValue(randomInt(1,29));

        row.createCell(4).setCellValue(randomInt(1,49));

        row.createCell(5).setCellValue(randomInt(1,4));

        row.createCell(6).setCellValue(randomDecimal(60,85.9));

        row.createCell(7).setCellValue(randomInt(1,17));
    }

    private static int randomInt(int min, int max) {

        return min + r.nextInt(max - min + 1);
    }

    private static double randomDecimal(double min, double max) {

        double val = min + (r.nextDouble() * (max - min));

        return Math.round(val * 10.0) / 10.0;
    }
}