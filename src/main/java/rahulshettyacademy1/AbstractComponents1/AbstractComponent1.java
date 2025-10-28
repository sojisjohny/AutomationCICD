package rahulshettyacademy1.AbstractComponents1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy1.pageobjects1.CartPage1;
import rahulshettyacademy1.pageobjects1.OrderPage1;

public class AbstractComponent1 {

	public WebDriver driver;
	
	public AbstractComponent1(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderHeader;

	public void waitForElementToApprear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForElementToDisapprear(WebElement spinner) throws InterruptedException {
		Thread.sleep(1000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
//		wait.until(ExpectedConditions.invisibilityOf(spinner));
	}
	
	public CartPage1 goToCartPage() {
		cartHeader.click();
		CartPage1 cartPage1 = new CartPage1(driver);
		return cartPage1;
	}
	public OrderPage1 goToOrdersPage() {
		orderHeader.click();
		OrderPage1 orderPage1 = new OrderPage1(driver);
		return orderPage1;
	}

}
