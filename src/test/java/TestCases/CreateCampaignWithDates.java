package TestCases;
    import java.io.IOException;
	import org.openqa.selenium.WebElement;
	import org.testng.annotations.Test;

import Baseclass.Baseclass;
import POM.CreateCampaign;
import POM.Homepage;
import ExcelFileUtility.ExcelFile;
import JavaFileUtility.JavaUtility;
import WebdriverUtility.WebDriverUtility;

	public class CreateCampaignWithDates extends Baseclass {
		@Test(groups = "Smoke")
	public  void CreateCampaignWithDates() throws InterruptedException, IOException {

		/*
		PropertiesFile putil= new PropertiesFile();
		String URL=putil.getDataFromPropertiesFile("URl");
		String USERNAME=putil.getDataFromPropertiesFile("UserName");
		String PASSWORD=putil.getDataFromPropertiesFile("Pass");
*/
			
		ExcelFile eutil= new ExcelFile();
		String campaignName=eutil.getExcelCellData("Sheet1", 1, 0);
		String targetSizes=	eutil.getExcelCellData("Sheet1", 1, 2);

		WebDriverUtility wutil= new WebDriverUtility();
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
	    cpage.getTargetSize().clear();
	    cpage.getTargetSize().sendKeys(targetSizes);
	    
	   
	    
	    cpage.getCampaignName().sendKeys(campaignName);
	    JavaUtility jutil = new JavaUtility();
		String dateRequired= jutil.toGetRequired(24);
		cpage.getExpectedCloseDate().sendKeys(dateRequired);
		Thread.sleep(3000);
	    cpage.getCreateCampaign().click();
	    
	    WebElement alert = hpage.gettoastMessage();
	    wutil.waitforVisibilityofElement(driver, alert);
	    hpage.getcloseToast().click();

	}
	}