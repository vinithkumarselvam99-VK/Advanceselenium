package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class getdatafromexcel1 {

	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		 System.setProperty("webdriver.edge.driver", "C:\\Users\\admin\\eclipse-workspace\\msedgedriver.exe");
		 
		  
		WebDriver driver = new EdgeDriver();
		  driver.manage().window().maximize();
		 
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
			  FileInputStream fis1 = new FileInputStream("C:\\project1\\src\\test\\resources\\CommonData.properties");
			  Properties pro = new Properties();
			  pro.load(fis1);
			  String url = pro.getProperty("URl");
			  String user = pro.getProperty("UserName");
			  String pass = pro.getProperty("Pass");
		  	driver.get(url);
		 
		  	FileInputStream fis2 = new FileInputStream("C:\\project1\\src\\Excel\\TestCase.xlsx");
		  
			Workbook wb= WorkbookFactory.create(fis2);
			
			Sheet sh= wb.getSheet("Sheet1");
			Row row= sh.getRow(1);
			Cell cell= row.getCell(0);
			
			Row row1= sh.getRow(1);
			Cell cell1= row1.getCell(1);
			
			Row row2= sh.getRow(1);
			Cell cell2= row2.getCell(2);
			
			String campaignName=cell.getStringCellValue();
			String campaignName1=cell1.getStringCellValue();
			String campaignName2=cell2.getStringCellValue();
		  
			Thread.sleep(5);
			
			driver.findElement(By.id("username")).sendKeys(user);
			Thread.sleep(3000);
			driver.findElement(By.id("inputPassword")).sendKeys(pass);
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			driver.findElement(By.xpath("//span[text() = 'Create Campaign']")).click();
			
			driver.findElement(By.name("campaignName")).sendKeys(campaignName);
			driver.findElement(By.name("targetSize")).sendKeys(campaignName2);
			driver.findElement(By.name("campaignStatus")).sendKeys(campaignName1);
				
	}

}