package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {

    public FileInputStream fi;
    public FileOutputStream fo;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;
    public CellStyle style;
    String path;

    // Constructor
    public XLUtility(String path)
    {
        this.path = path;
    }

    // Get Row Count
    public int getRowCount(String sheetName) throws IOException
    {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        int rowcount = sheet.getLastRowNum();

        workbook.close();
        fi.close();

        return rowcount;
    }


    // Get Cell Count
    public int getCellCount(String sheetName, int rownum) throws IOException
    {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);
        int cellcount = row.getLastCellNum();

        workbook.close();
        fi.close();

        return cellcount;
    }


    // ✅ THIS METHOD WAS MISSING (Main Fix)
    public String getCellData(String sheetName, int rownum, int colnum) throws IOException
    {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);
        cell = row.getCell(colnum);

        String data;

        try
        {
            DataFormatter formatter = new DataFormatter();
            data = formatter.formatCellValue(cell);
        }
        catch(Exception e)
        {
            data = "";
        }

        workbook.close();
        fi.close();

        return data;
    }



    // Set Cell Data
    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException
    {

        File xlfile = new File(path);

        if(!xlfile.exists())
        {
            workbook = new XSSFWorkbook();
            fo = new FileOutputStream(path);
            workbook.write(fo);
            fo.close();
        }


        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);


        if(workbook.getSheetIndex(sheetName) == -1)
        {
            workbook.createSheet(sheetName);
        }


        sheet = workbook.getSheet(sheetName);


        if(sheet.getRow(rownum) == null)
        {
            sheet.createRow(rownum);
        }

        row = sheet.getRow(rownum);


        cell = row.createCell(colnum);
        cell.setCellValue(data);


        fo = new FileOutputStream(path);
        workbook.write(fo);


        workbook.close();
        fi.close();
        fo.close();

    }



    // Optional Method for DataProvider (Excel to Object Array)
    public static Object[][] getExcelData(String filePath, String sheetName) throws IOException
    {

        FileInputStream fis = new FileInputStream(filePath);

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        XSSFSheet sheet = workbook.getSheet(sheetName);


        int rowCount = sheet.getPhysicalNumberOfRows();

        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();


        Object[][] data = new Object[rowCount - 1][colCount];


        for (int i = 1; i < rowCount; i++)
        {

            XSSFRow row = sheet.getRow(i);

            for (int j = 0; j < colCount; j++)
            {

                DataFormatter formatter = new DataFormatter();

                data[i - 1][j] = formatter.formatCellValue(row.getCell(j));

            }

        }


        workbook.close();

        fis.close();

        return data;

    }

}