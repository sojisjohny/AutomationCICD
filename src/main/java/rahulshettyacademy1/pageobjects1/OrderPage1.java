package rahulshettyacademy1.pageobjects1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy1.AbstractComponents1.AbstractComponent1;

public class OrderPage1 extends AbstractComponent1 {

	public WebDriver driver;

	public OrderPage1(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> orderProducts;
	


	public Boolean verifyOrderDisplay(String productName) {
		Boolean match = orderProducts.stream()
				.anyMatch(orderproduct -> orderproduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	

}