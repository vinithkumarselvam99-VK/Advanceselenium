package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
    
	WebDriver driver;
	public Homepage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	    @FindBy(linkText = "Campaigns")
	    private WebElement campaigns;
	    
		@FindBy(linkText = "Contacts")
		private WebElement contacts;
		
		@FindBy(linkText = "Products")
		private WebElement products;
		 
		@FindBy(xpath = "//*[name( ) ='svg' and  @aria-hidden=\\\"true\\\"]")
		private WebElement profile;
		
		@FindBy(xpath = "//div[contains(text(),\\\"Logout\\\")]")
		private WebElement logout;
		
		@FindBy(xpath="//span[text()='Create Campaign']")
		private WebElement CreateCampaign;
		
		@FindBy(xpath="//div[@role='alert']")
		private WebElement toastMessage;
		
		@FindBy(xpath="//button[@aria-label='close']")
		private WebElement closeToast;
		
		@FindBy(xpath="//span[text()='Add Product']")
		private WebElement AddProduct;
		
		public WebElement getAddProduct() {
			return AddProduct;
		}
		public WebElement getcloseToast() {
			return closeToast;
		}
		
		public WebElement gettoastMessage() {
			return toastMessage;
		}
		
		public WebElement getCampaigns() {
			return campaigns;
		}

		public WebElement getContacts() {
			return contacts;
		}

		public WebElement getProducts() {
			return products;
		}

		public WebElement getProfile() {
			return profile;
		}

		public WebElement getLogout() {
			return logout;
		}
		
		public WebElement getCreateCampaign() {
			return CreateCampaign;
		}
				
}
