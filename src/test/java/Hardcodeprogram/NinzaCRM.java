package Hardcodeprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;


public class NinzaCRM {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver", "C:\\Users\\admin\\eclipse-workspace\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		//Navigating to application
		driver.get("http://49.249.28.218:8098/");
		Thread.sleep(2000);
		
		//login to Ninja CRM
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type =\"submit\"]")).submit();
		
	    //create campaign
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class=\"btn btn-info\"]")).click();

		//updating campaign
		driver.findElement(By.name("campaignName")).sendKeys("Bike -Pulsar V six");
		driver.findElement(By.name("targetSize")).clear();
		driver.findElement(By.name("targetSize")).sendKeys("500");
		driver.findElement(By.xpath("//button[contains (text( ),\"Create Campaign\")]")).submit();
		Thread.sleep(2000);
		
		//Validating the success message
		String SuccessMsg = driver.findElement(By.xpath("//div[@class =\"Toastify__toast-body\"]")).getText();	
		if (SuccessMsg.contains("Successfully Added")) {
		    System.out.println("Test case Passed");			
		}
		else 
			{
			System.out.println("Test case failed");
			}	
		
		Thread.sleep(4000);
		
		//logout
		Actions act =  new Actions(driver);
		WebElement profile = driver.findElement(By.xpath("//*[name( ) ='svg' and  @aria-hidden=\"true\"]"));
        act.moveToElement(profile).click().perform();
        
        Thread.sleep(2000);
        WebElement Logout = driver.findElement(By.xpath("//div[contains(text(),\"Logout\")]"));
        act.moveToElement(Logout).click().perform();
	}
}


