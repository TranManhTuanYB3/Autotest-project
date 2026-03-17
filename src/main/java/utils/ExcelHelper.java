package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelHelper {

    private Workbook workbook;
    private Sheet sheet;
    private String filePath;

    public ExcelHelper(String filePath, String sheetName) {
        try {
            this.filePath = filePath;
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getRowCount() {
        return sheet.getLastRowNum();
    }

    public int getColumnCount() {
        return sheet.getRow(0).getLastCellNum();
    }

    public String getCellData(int row, int col) {
        Cell cell = sheet.getRow(row).getCell(col);
        return cell.toString();
    }

    public int getColumnIndex(String columnName) {
        Row header = sheet.getRow(0);
        for(int i=0;i<header.getLastCellNum();i++){
            if(header.getCell(i).toString().equalsIgnoreCase(columnName)){
                return i;
            }
        }
        return -1;
    }

    public String getCellData(int row, String columnName){
        int colIndex = getColumnIndex(columnName);
        return getCellData(row,colIndex);
    }

    public List<Map<String,String>> getAllData(){
        List<Map<String,String>> data = new ArrayList<>();
        int rows = getRowCount();
        int cols = getColumnCount();
        for(int i=1;i<=rows;i++){
            Map<String,String> rowData = new HashMap<>();
            for(int j=0;j<cols;j++){
                String key = sheet.getRow(0).getCell(j).toString();
                String value = getCellData(i,j);
                rowData.put(key,value);
            }
            data.add(rowData);
        }
        return data;
    }

    public void setCellData(int row,int col,String value){
        try{
            Row rowObj = sheet.getRow(row);
            if(rowObj == null){
                rowObj = sheet.createRow(row);
            }
            Cell cell = rowObj.getCell(col);
            if(cell == null){
                cell = rowObj.createCell(col);
            }
            cell.setCellValue(value);
            FileOutputStream fos = new FileOutputStream(filePath);
            workbook.write(fos);
            fos.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
