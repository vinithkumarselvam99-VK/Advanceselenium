package TestCases;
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
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Baseclass.Baseclass;
import POM.AddProduct;
	import POM.Homepage;
	import POM.Loginpage;
	import ExcelFileUtility.ExcelFile;
	import PropertiesFileUtility.PropertieUtility;
	import WebdriverUtility.WebDriverUtility;

	public class CreateProduct extends Baseclass {
		
		@Test(groups = "Smoke")
	public  void CreateProduct()  throws EncryptedDocumentException, IOException, InterruptedException {

		
			/*
		PropertiesFile putil= new PropertiesFile();
		String URL=putil.getDataFromPropertiesFile("URl");
		String USERNAME=putil.getDataFromPropertiesFile("UserName");
		String PASSWORD=putil.getDataFromPropertiesFile("Pass");
		*/

		
		ExcelFile eutil= new ExcelFile();
		String productName=	eutil.getExcelCellData("Sheet2", 1, 0);
		String productCategory=	eutil.getExcelCellData("Sheet2", 1, 1);

		String vendorName=	eutil.getExcelCellData("Sheet2", 1, 2);
		
		WebDriverUtility wutil= new WebDriverUtility();
		/*
		//launch browser
		System.setProperty("webdriver.edge.driver", "C:\\Drivers\\msedgedriver.exe");
	    WebDriverUtility wutil= new WebDriverUtility();
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		wutil.waitForPageToload(driver);
		driver.get(URL);
		
		
	    LoginPage lp = new LoginPage(driver);
	    lp.getUN().sendKeys(USERNAME);
	    lp.getPW().sendKeys(PASSWORD);
	    lp.getLoginbtn().click();
	    
	    */

	    //driver.switchTo().alert().accept();
	    Homepage hpage= new Homepage(driver);
	    hpage.getProducts().click();
	    hpage.getAddProduct().click();

	    AddProduct ppage= new AddProduct(driver);
	    ppage.getProductName().sendKeys(productName);
	    WebElement productcatdd=ppage.getProductCategory();
	    
		wutil.select(productcatdd, productCategory);
		WebElement vendordd= ppage.getSelectvendor();
		wutil.selectByVisibleText(vendordd,vendorName);

			
		//campaign Status
		//  driver.findElement(By.xpath("//button[@type='submit']")).click();

		WebElement alert = hpage.gettoastMessage();
	    wutil.waitforVisibilityofElement(driver, alert);
	    hpage.getcloseToast().click();

	}
	}