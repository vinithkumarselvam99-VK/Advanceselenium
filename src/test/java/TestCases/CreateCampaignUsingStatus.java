package TestCases;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Baseclass.Baseclass;
import POM.CreateCampaign;
import POM.Homepage;
import ExcelFileUtility.ExcelFile;
import WebdriverUtility.WebDriverUtility;

	public class CreateCampaignUsingStatus extends Baseclass {
		
	@Test(groups = "Smoke")
	public  void CreateCampaignUsingStatus()  throws InterruptedException, EncryptedDocumentException, IOException {
			WebDriverUtility wutil= new WebDriverUtility();
			/*
		//Properties File Code
		PropertiesFile putil= new PropertiesFile();
		String URL=putil.getDataFromPropertiesFile("URl");
		String USERNAME=putil.getDataFromPropertiesFile("UserName");
		String PASSWORD=putil.getDataFromPropertiesFile("Pass");
			 */

			
		//Excel Test Data Fetching Code
		ExcelFile eutil= new ExcelFile();
		String campaignName=eutil.getExcelCellData("Sheet1", 1, 0);
		String targetSizes=	eutil.getExcelCellData("Sheet1", 1, 2);
		String status=	eutil.getExcelCellData("Sheet1", 1, 1);
		
		
		/*
		//launch browser
		System.setProperty("webdriver.edge.driver", "C:\\Drivers\\msedgedriver.exe");
	    WebDriverUtility wutil= new WebDriverUtility();
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		wutil.waitForPageToload(driver);
		driver.get(URL);
		*/
		
		/*
	    LoginPage lp = new LoginPage(driver);
	    lp.getUN().sendKeys(USERNAME);
	    lp.getPW().sendKeys(PASSWORD);
	    lp.getLoginbtn().click();
	    */

	    Homepage hpage= new Homepage(driver);
	    hpage.getCampaigns().click();
	    hpage.getCreateCampaign().click();
		

	    
	    CreateCampaign cpage=new CreateCampaign(driver);
	    cpage.getCampaignName().sendKeys(campaignName);
	    cpage.getCampaignStatus().sendKeys(status);
	    cpage.getCreateCampaign().click();
	    
	   // WebElement alert = hpage.toastMessage();
	  //  wutil.waitforVisibilityofElement(driver, alert);
	    
	    WebElement alert = hpage.gettoastMessage();
	    wutil.waitforVisibilityofElement(driver, alert);
	    hpage.getcloseToast().click();
	}
	}