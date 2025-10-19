package PoiScanner;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PoiScannerWriteExcelA {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+ "\\testdata\\Scanner.xlsx ");

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("DynamicData");
		
		Scanner scn = new Scanner(System.in);
		
		System.out.println("Enter how many row");
		int noOfRow= scn.nextInt();
		
		System.out.println("Enter how many Cell");
		int noOfCells= scn.nextInt();
		
		for(int r=0; r<noOfRow; r++)
		{
			XSSFRow currentRow = sheet.createRow(r);
			for(int c=0; c<noOfCells; c++)
			{
				XSSFCell cell = currentRow.createCell(c);
				cell.setCellValue(scn.next());
			}
		}
		
		workbook.write(file);
		
		workbook.close();
		file.close();
		
		System.out.println("File is created..................");
		
		
		
		
		
		
		
		
		
		
		
	}

}
