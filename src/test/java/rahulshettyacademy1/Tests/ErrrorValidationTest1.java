package rahulshettyacademy1.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;

import rahulshettyacademy1.TestComponents.BaseTest;
import rahulshettyacademy1.TestComponents.Retry;
import rahulshettyacademy1.pageobjects1.CartPage1;

import rahulshettyacademy1.pageobjects1.ProductCatalogue1;

public class ErrrorValidationTest1 extends BaseTest {

	@Test(groups = { "ErrorHandling" }, retryAnalyzer = Retry.class)
	public void loginErrorValidation() throws IOException, InterruptedException {

		landingPage1.loginApplication("anumol@gmail.com", "anu@1234");
		String errorMessage = landingPage1.getErrorMessage();
		
	}

	@Test
	public void productValidation() throws IOException, InterruptedException {

		String productName = "ZARA COAT 3";
		ProductCatalogue1 productCatalogue1 = landingPage1.loginApplication("sojisjohny98@gmail.com", "Soji@1234");

		List<WebElement> productsList = productCatalogue1.getProductsList();
		productCatalogue1.addProductToCart(productName);
		CartPage1 cartPage1 = productCatalogue1.goToCartPage();

		Boolean match = cartPage1.verifyProductDisplay(productName);

		Assert.assertTrue(match);

	}

}
