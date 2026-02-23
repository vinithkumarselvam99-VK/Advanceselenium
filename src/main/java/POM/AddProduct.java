package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddProduct {
	WebDriver driver;
	public AddProduct(WebDriver driver)
	 {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="productId")
	private WebElement productId;
	
	@FindBy(name="productName")
	private WebElement productName;
	
	@FindBy(name="productCategory")
	private WebElement productCategory;
	
	@FindBy(name="quantity")
	private WebElement quantity;
	
	@FindBy(name="price")
	private WebElement priceperunit;
	
	@FindBy(name="vendorId")
	private WebElement selectvendor;
	
	@FindBy(xpath="//button[text()='Add']")
	private WebElement addproduct;
	public WebElement getProductId() {
		return productId;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getPriceperunit() {
		return priceperunit;
	}

	public WebElement getSelectvendor() {
		return selectvendor;
	}

	public WebElement getAddproduct() {
		return addproduct;
	}
	
	
}