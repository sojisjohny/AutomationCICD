package rahulshettyacademy1.pageobjects1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy1.AbstractComponents1.AbstractComponent1;
	
public class CheckOutPage1 extends AbstractComponent1 {
	public WebDriver driver;
	public CheckOutPage1(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".action__submit")
	WebElement submit;

	@FindBy(css = "[placeholder='Select Country']")
	WebElement selectCountryField;
	@FindBy(css = ".ta-item:nth-of-type(2)")
	WebElement selectCountry; 
	
	By country = By.cssSelector(".ta-results");
	
	// payment section
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(selectCountryField, countryName).build().perform();
		waitForElementToApprear(country);
		selectCountry.click();
	}

	public ConfirmationPage1 submitOrder() {
		submit.click();
		return new ConfirmationPage1(driver);
	}

}
