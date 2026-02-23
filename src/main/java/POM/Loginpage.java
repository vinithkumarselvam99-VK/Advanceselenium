package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
   WebDriver driver;
   public Loginpage (WebDriver driver){
	   this.driver = driver;
	   PageFactory.initElements(driver,this);
	   
   }

   @FindBy(id = "username")
   private WebElement un;
   
   @FindBy(id = "inputpassword")
   private WebElement pw;
   
   @FindBy(xpath ="//button[text()='Sign In']")
   private WebElement button;
   
   public WebDriver getDriver() {
	return driver;
   }

   public WebElement getUn() {
	return un;
   }

   public WebElement getPw() {
	return pw;
   }

   public WebElement getButton() {
	return button;
   }
}
