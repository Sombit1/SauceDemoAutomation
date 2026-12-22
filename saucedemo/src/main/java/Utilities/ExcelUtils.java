package Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelUtils {

	public static Object[][] readExcel(String filepath) throws Exception{
		
		FileInputStream file=new FileInputStream(filepath);
		Workbook workbook=new XSSFWorkbook(file);
		Sheet sheet=  (Sheet) workbook.getSheet("loginData");
		int rows= ((org.apache.poi.ss.usermodel.Sheet) sheet).getLastRowNum();
		int cols= ((org.apache.poi.ss.usermodel.Sheet) sheet).getRow(0).getLastCellNum();
		
		Object[][] data=new Object[rows][cols];
		DataFormatter formater= new DataFormatter();
		for(int i=1;i<=rows;i++) {
			Row row=((org.apache.poi.ss.usermodel.Sheet) sheet).getRow(i);
			for(int j=0;j<cols;j++) {
				Cell cell=(row==null)?null:row.getCell(j);
				data[i-1][j]= formater.formatCellValue(cell);
//				data[i-1][j]= ((org.apache.poi.ss.usermodel.Sheet) sheet).getRow(i).getCell(j).toString();
			}
		}
		
		workbook.close();
		file.close();
		return  data;
	}
}
