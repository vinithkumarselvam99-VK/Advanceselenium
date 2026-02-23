package TestCases;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Baseclass.Baseclass;
import ExcelFileUtility.ExcelFile;
import POM.Homepage;
import POM.Loginpage;
import POM.CreateCampaign;
import PropertiesFileUtility.PropertieUtility;
import WebdriverUtility.WebDriverUtility;

	public class CreateCampaignTestcases extends Baseclass {
		@Test(groups = "Regression")
	
		public  void CreateCampaign() throws IOException, InterruptedException {

		WebDriverUtility wutil= new WebDriverUtility();
		/*
		PropertiesFile putil= new PropertiesFile();
		String URL=putil.getDataFromPropertiesFile("URl");
		String USERNAME=putil.getDataFromPropertiesFile("UserName");
		String PASSWORD=putil.getDataFromPropertiesFile("Pass"); */

			
		//Excel Test Data Fetching Code
		ExcelFile eutil= new ExcelFile();
		String campaignName=eutil.getExcelCellData("Sheet1", 1, 0);
		String targetSizes=	eutil.getExcelCellData("Sheet1", 1, 2);

		
		/*
		//launch browser
		System.setProperty("webdriver.edge.driver", "C:\\\\Drivers\\\\msedgedriver.exe");
	    WebDriverUtility wutil= new WebDriverUtility();
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		wutil.waitForPageToload(driver);
		driver.get(URL); */
		
		/*
	    LoginPage lp = new LoginPage(driver);
	    lp.getUN().sendKeys(USERNAME);
	    lp.getPW().sendKeys(PASSWORD);
	    lp.getLoginbtn().click(); */

	    Homepage hpage= new Homepage(driver);
	    hpage.getCampaigns().click();
	    hpage.getCreateCampaign().click();
	    
	    
	    CreateCampaign cpage=new CreateCampaign(driver);
	    cpage.getTargetSize().clear();
	    cpage.getTargetSize().sendKeys(targetSizes);
	    
	  
	    
	    cpage.getCampaignName().sendKeys(campaignName);
	    cpage.getCreateCampaign().click();
	    
	    
	    WebElement alert = hpage.gettoastMessage();
	    wutil.waitforVisibilityofElement(driver, alert);
	    hpage.getcloseToast().click();
	    
	    
	}
	}