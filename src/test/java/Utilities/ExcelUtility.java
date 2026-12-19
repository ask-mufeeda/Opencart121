package Utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    public FileInputStream fi;
    public FileOutputStream fo;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;

    String path;

    public ExcelUtility(String path) {
        this.path = path;
    }

    // Get total number of rows
    public int getRowCount(String sheetName) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        int rowcount = sheet.getLastRowNum();

        workbook.close();
        fi.close();

        return rowcount;
    }

    // Get total number of cells
    public int getCellCount(String sheetName, int rownum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);

        int cellcount = 0;

        if (row != null) {
            cellcount = row.getLastCellNum();
        }

        workbook.close();
        fi.close();

        return cellcount;
    }

    // Get cell data
    public String getCellData(String sheetName, int rownum, int colnum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);

        String data = "";

        if (row != null) {

            cell = row.getCell(colnum);

            if (cell != null) {

                DataFormatter formatter = new DataFormatter();
                data = formatter.formatCellValue(cell);
            }
        }

        workbook.close();
        fi.close();

        return data;
    }

    // Set cell data
    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);

        if (row == null) {
            row = sheet.createRow(rownum);
        }

        cell = row.getCell(colnum);

        if (cell == null) {
            cell = row.createCell(colnum);
        }

        cell.setCellValue(data);

        fi.close();

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fo.close();
    }
}