

package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	
	
	public static String getString(int i,int j,String sheetName) {
		String file_path="C:\\Users\\aruna\\OneDrive\\Desktop\\TestingData.xlsx";
		try(FileInputStream fi = new FileInputStream(new File(file_path));
				XSSFWorkbook wb = new XSSFWorkbook(fi)){
			
			
			XSSFSheet sheet=  wb.getSheet(sheetName);
			if(sheet==null) {
				return "";
			}
			XSSFRow row =sheet.getRow(i);
			if(row==null) {
				return "";
			}
			XSSFCell cell = row.getCell(j);
			if(cell==null) {
				return "";			}
			DataFormatter formatter= new DataFormatter();
			return formatter.formatCellValue(cell);
			
			
		}catch (IOException e) {
			e.printStackTrace();
			return "";
		}
	}
	public static int getRowCount(String sheetName) {
			String xlPath="";
		try(FileInputStream fi = new FileInputStream(new File(xlPath));
					XSSFWorkbook wb = new XSSFWorkbook(fi)) {
						
						XSSFSheet sheet = wb.getSheet(sheetName);
						if(sheet ==null) {
							return 0;
							}
						return sheet.getPhysicalNumberOfRows();
						
						
						}catch(IOException e) {
							e.printStackTrace();
							return 0;
					}
					
	}	
	
}
