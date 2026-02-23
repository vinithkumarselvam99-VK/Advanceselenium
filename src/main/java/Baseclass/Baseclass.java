package Baseclass;

	import java.io.IOException;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.Reporter;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.BeforeTest;

	import POM.Homepage;
	import POM.Loginpage;
	import PropertiesFileUtility.PropertieUtility;

	public class Baseclass {

		
		public WebDriver driver=null;
		public static WebDriver sdriver=null;
		public PropertieUtility putil = new PropertieUtility();
		
		@BeforeSuite (groups = {"Smoke", "Regression"})
		public void beforeSuite() {
			
			Reporter.log("Before Suite", true);
		}
		
		@AfterSuite (groups = {"Smoke", "Regression"})
		public void afterSuite() {
			Reporter.log("After SUite", true);
		}
		
		@BeforeTest (groups = {"Smoke", "Regression"})
		public void beforeTest() {
			Reporter.log("Preconditions");
		}
		
		@AfterTest (groups = {"Smoke", "Regression"})
		public void afterTest() {
			Reporter.log("Post Conditions");
		}
		
		@org.testng.annotations.BeforeClass (groups = {"Smoke", "Regression"})
		public void beforeClass() throws IOException {

		String browser=putil.getDataFromPropertieUtiltiy("browser");
		if(browser.equals("edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\admin\\eclipse-workspace\\msedgedriver.exe");
			driver=new EdgeDriver();
			
		} else 	if(browser.equals("chrome")) {
			driver=new ChromeDriver();
			
		}else 	if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
			
			
		}
		sdriver=driver;
		System.out.println("Launch Browser");
		driver.manage().window().maximize();
			
		}
		
		@BeforeMethod (groups = {"Smoke", "Regression"})
		public void beforeMethod() throws IOException {
			String url=putil.getDataFromPropertieUtiltiy("URl");
			String username=putil.getDataFromPropertieUtiltiy("UserName");
			String password=putil.getDataFromPropertieUtiltiy("Pass");

			    driver.get(url);
			    Loginpage lp = new Loginpage(driver);
			    lp.getUn().sendKeys(username);
			    lp.getPw().sendKeys(password);
			    lp.getButton().click();
			    System.out.println("Login Completed");

			
		}
		
			
			@AfterMethod (groups = {"Smoke", "Regression"})
			public void afterMethod() {
				
				Homepage hutil= new Homepage(driver);
				hutil.getProfile().click();
				hutil.getLogout().click();
				
			}
			
			@org.testng.annotations.AfterClass (groups = {"Smoke", "Regression"})
			public void afterClass() throws IOException {
			
				
				System.out.println("Closing Browser");
				driver.quit();
					
				}
			}

