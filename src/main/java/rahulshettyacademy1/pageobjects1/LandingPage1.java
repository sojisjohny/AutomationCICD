package rahulshettyacademy1.pageobjects1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy1.AbstractComponents1.AbstractComponent1;

public class LandingPage1 extends AbstractComponent1{
	
	WebDriver driver;

	public LandingPage1(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id ="userEmail")
	WebElement userEmail;
	
	@FindBy(id ="userPassword")
	WebElement userPassword;
	
	@FindBy(id ="login")
	WebElement submit;
	
	@FindBy(css ="[class*='flyInOut']")
	WebElement errorMessage;
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public ProductCatalogue1 loginApplication(String email,String pwd) {
		userEmail.sendKeys(email);
		userPassword.sendKeys(pwd);
		submit.click();
		ProductCatalogue1 productCatalogue1 = new ProductCatalogue1(driver);
		return productCatalogue1;
	}
	
	public String getErrorMessage() {
		return errorMessage.getText();
	}
	
	
	
	
}
