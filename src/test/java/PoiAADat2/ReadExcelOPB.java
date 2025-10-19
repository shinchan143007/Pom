package PoiAADat2;

import java.io.FileInputStream;
import java.io.IOException;

import javax.swing.plaf.synth.SynthOptionPaneUI;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelOPB {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+ "\\testdata\\Book1.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int totalRow = sheet.getLastRowNum();
		
		int totalCell = sheet.getRow(1).getLastCellNum();
		
		System.out.println("Number Of Row : "+ totalRow);
		
		System.out.println("Number of Colum :"+ totalCell);
		
		for(int r=0; r<totalRow; r++)
		{
			XSSFRow currentRow = sheet.getRow(r);
			for(int c=0; c<totalCell; c++)
			{
				
				XSSFCell cell = currentRow.getCell(c);
				//System.out.println(cell.toString());
				
				System.out.print(cell.toString()+ "\t");
				
			}
			
			System.out.println();
		}
		
		//workbook.close();
		//file.close();
		
		
		
		
		
		
		
		
		
		
	}

}
