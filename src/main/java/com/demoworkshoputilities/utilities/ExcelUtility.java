package com.demoworkshoputilities.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

public String readExcelFile(String sheetName, int rowName, int cellName) throws IOException {
	String filePath =FrameworkConstant.excelfilepath;
	
	try(FileInputStream fis = new FileInputStream(filePath);
			XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
		XSSFSheet sheet = workbook.getSheet(sheetName);
		String data = sheet.getRow(rowName).getCell(cellName).getStringCellValue();
		return data;	
	} 
}

public void writeExcelFile(String sheetName, int rowName, int cellName, String data) throws IOException {
	String filePath =FrameworkConstant.excelfilepath;
	
	try(FileInputStream fis = new FileInputStream(filePath); 
		XSSFWorkbook workbook = new XSSFWorkbook(fis)){
		XSSFSheet sheet = workbook.getSheet(sheetName);
		// Check and create row if it doesn't exist
        if (sheet.getRow(rowName) == null) {
            sheet.createRow(rowName);
        }
        // Check and create cell if it doesn't exist
        if (sheet.getRow(rowName).getCell(cellName) == null) {
            sheet.getRow(rowName).createCell(cellName);
        }
		// Write data into cell
        sheet.getRow(rowName).getCell(cellName).setCellValue(data);
        // Save changes into Excel file
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            workbook.write(fos);
        }
	}
}

}
