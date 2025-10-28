package rahulshettyacademy1.pageobjects1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy1.AbstractComponents1.AbstractComponent1;

public class ConfirmationPage1 extends AbstractComponent1 {
	public WebDriver driver;

	public ConfirmationPage1(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".hero-primary")
	WebElement confirmMessage;

	public String getConfirmMessage() {
		return confirmMessage.getText();
	}
}
