package rahulshettyacademy1.StepDefinition1;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy1.TestComponents.BaseTest;
import rahulshettyacademy1.pageobjects1.CartPage1;
import rahulshettyacademy1.pageobjects1.CheckOutPage1;
import rahulshettyacademy1.pageobjects1.ConfirmationPage1;
import rahulshettyacademy1.pageobjects1.LandingPage1;
import rahulshettyacademy1.pageobjects1.ProductCatalogue1;

public class StepDefinitionimpl extends BaseTest {
	public LandingPage1 landingPage1;
	public ProductCatalogue1 productCatalogue1;
	public CartPage1 cartPage1;
	public CheckOutPage1 checkOutPage1;
	public ConfirmationPage1 confirmationPage1;


	@Given("I landed on Ecommerce page")
	public void i_landed_on_Ecommerce_page() throws IOException {
		landingPage1 = launchApplication();
	}

	@Given("^Logged in the username (.+) and password (.+)$")
	public void logged_in_the_username_and_password(String username, String password) {
		productCatalogue1 = landingPage1.loginApplication(username, password);
	}

	@When("^I add product (.+) to the cart$")
	public void i_add_product_productName_to_the_cart(String productName) throws InterruptedException {
		List<WebElement> productsList = productCatalogue1.getProductsList();
		productCatalogue1.addProductToCart(productName);

	}

	@When("^checkout (.+) and submit the order$")
	public void checkout_productName_and_submit_the_order(String productName) {
		cartPage1 = productCatalogue1.goToCartPage();
		Boolean match = cartPage1.verifyProductDisplay( productName);
		Assert.assertTrue(match);
		checkOutPage1 = cartPage1.goToCheckOut();
		checkOutPage1.selectCountry("india");
		confirmationPage1 = checkOutPage1.submitOrder();
	}

	@Then("{string} is displayed on confirmation Page")
	public void is_displayed_on_confirmation_page(String string) {
		String confirmMessage = confirmationPage1.getConfirmMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then("{string} is displayed")
	public void is_displayed(String string) {
		Assert.assertEquals(string, landingPage1.getErrorMessage());
		driver.close();
	}
}
