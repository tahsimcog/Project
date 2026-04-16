package Data;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class getDataFromExcel {
    public static FileOutputStream fo;
    public static FileInputStream fi;
    public static XSSFWorkbook wb;
    public static XSSFSheet sh;
    public static XSSFRow row;
    public static XSSFCell cell;
    public static CellStyle style;


    public static String[][] getsElements(String path, String xlSheet) throws IOException {
        FileInputStream fis      = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet    = workbook.getSheet(xlSheet);

        int           totalRows = sheet.getLastRowNum(); // last row index (header is row 0)
        DataFormatter formatter = new DataFormatter();   // formats numbers as displayed in Excel
        String[][]    data      = new String[totalRows][8];
        for (int i = 1; i <= totalRows; i++) {
            XSSFRow row = sheet.getRow(i);
            for (int j = 0; j < 8; j++) {
                XSSFCell cell = row.getCell(j);
                // DataFormatter returns "20" not "20.0" for whole-number cells
                data[i - 1][j] = (cell != null) ? formatter.formatCellValue(cell).trim() : "";
            }
        }

        fis.close();
        workbook.close();
        return data;
    }
    public static void setCellDatas(String xlfile, String xlsheet, int rownum, int colnum, String data) throws IOException {
        fi = new FileInputStream(xlfile);
        wb = new XSSFWorkbook(fi);
        sh = wb.getSheet(xlsheet);

        if (sh == null) {
            sh = wb.createSheet(xlfile);
        }
        if (sh.getRow(rownum) == null) {
            row = sh.createRow(rownum);
        } else {
            row = sh.getRow(rownum);
        }
        if (row.getCell(colnum) == null) {
            cell = row.createCell(colnum);
        } else {
            cell = row.getCell(colnum);
        }
        if (data.equals(" ")) {
            cell.setCellValue("null");
        } else {
            cell.setCellValue(data);
        }
        fo = new FileOutputStream(xlfile);
        wb.write(fo);
        wb.close();
        fo.close();
        fi.close();
    }
    public static void fillGreenColor(String xlfile, String xlsheet, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(xlfile);
        wb = new XSSFWorkbook(fi);
        sh = wb.getSheet(xlsheet);
        row = sh.getRow(rownum);
        cell = row.getCell(colnum);

        style = wb.createCellStyle();
        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);
        fo = new FileOutputStream(xlfile);
        wb.write(fo);
        wb.close();
        fo.close();
        fi.close();
    }

    public static void fillRedColor(String xlfile, String xlsheet, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(xlfile);
        wb = new XSSFWorkbook(fi);
        sh = wb.getSheet(xlsheet);
        row = sh.getRow(rownum);
        cell = row.getCell(colnum);

        style = wb.createCellStyle();
        style.setFillForegroundColor(IndexedColors.RED.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);
        fo = new FileOutputStream(xlfile);
        wb.write(fo);
        wb.close();
        fo.close();
        fi.close();
    }

    public static String getCellData(String xPath, String xsheet, int rowIndex, int cellIndex) throws IOException {
        fi = new FileInputStream(xPath);
        wb = new XSSFWorkbook(fi);
        sh = wb.getSheet(xsheet);
        XSSFRow row = sh.getRow(rowIndex);
        XSSFCell cell = row.getCell(cellIndex);
        DataFormatter format = new DataFormatter();
        String input;
        if (cell != null) {
            input = format.formatCellValue(cell);
        } else {
            input = "";
        }

        wb.close();
        fi.close();
        return input;
    }
}



