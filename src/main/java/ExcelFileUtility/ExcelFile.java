package ExcelFileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFile {

	
		 public String getExcelCellData(String sheetName,int rowNum, int cellNum) throws EncryptedDocumentException, IOException {
				
				
				FileInputStream fis= new FileInputStream("C:\\project1\\src\\test\\resources\\DDT Excel\\Campain.xlsx");
				Workbook wb= WorkbookFactory.create(fis);
				String data=wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
				wb.close();
				return data;
				
			
		
	}

}