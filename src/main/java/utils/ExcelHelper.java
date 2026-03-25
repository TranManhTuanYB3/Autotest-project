package utils;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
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
            if (filePath.toLowerCase().endsWith(".xls")) {
                workbook = new HSSFWorkbook(fis);
            } else {
                workbook = new XSSFWorkbook(fis);
            }
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                sheet = workbook.getSheetAt(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ExcelHelper(String filePath, int sheetIndex) {
        try {
            this.filePath = filePath;
            FileInputStream fis = new FileInputStream(filePath);
            if (filePath.toLowerCase().endsWith(".xls")) {
                workbook = new HSSFWorkbook(fis);
            } else {
                workbook = new XSSFWorkbook(fis);
            }
            sheet = workbook.getSheetAt(sheetIndex);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getRowCount() {
        return sheet != null ? sheet.getLastRowNum() : 0;
    }

    public int getColumnCount() {
        Row header = sheet.getRow(0);
        return header != null ? header.getLastCellNum() : 0;
    }

    public String getCellData(int row, int col) {
        Row rowObj = sheet.getRow(row);
        if (rowObj == null) return "";
        Cell cell = rowObj.getCell(col);
        if (cell == null) return "";
        return getCellValueAsString(cell);
    }

    private String getCellValueAsString(Cell cell) {
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> {
                double num = cell.getNumericCellValue();
                if (num == (long) num) {
                    yield String.valueOf((long) num);
                }
                yield String.valueOf(num);
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            default -> "";
        };
    }

    public int getColumnIndex(String columnName) {
        Row header = sheet.getRow(0);
        if (header == null) return -1;
        for (int i = 0; i < header.getLastCellNum(); i++) {
            Cell cell = header.getCell(i);
            if (cell != null && getCellValueAsString(cell).trim().equalsIgnoreCase(columnName.trim())) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Get column index by letter: A=0, B=1, C=2, D=3, E=4
     */
    public static int columnLetterToIndex(String letter) {
        if (letter == null || letter.isEmpty()) return -1;
        int idx = 0;
        for (char c : letter.toUpperCase().toCharArray()) {
            idx = idx * 26 + (c - 'A' + 1);
        }
        return idx - 1;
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
