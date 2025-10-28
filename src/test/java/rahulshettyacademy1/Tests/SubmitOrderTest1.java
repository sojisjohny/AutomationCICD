package rahulshettyacademy1.Tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import rahulshettyacademy1.TestComponents.BaseTest;
import rahulshettyacademy1.pageobjects1.CartPage1;
import rahulshettyacademy1.pageobjects1.CheckOutPage1;
import rahulshettyacademy1.pageobjects1.ConfirmationPage1;
import rahulshettyacademy1.pageobjects1.OrderPage1;
import rahulshettyacademy1.pageobjects1.ProductCatalogue1;

public class SubmitOrderTest1 extends BaseTest {
//	String productName = "ZARA COAT 3";
	String countryName = "India";
	HashMap<String,String>input;
	
	@Test(dataProvider = "getData",groups= {"Purchase"})
	public void submitOrder1(HashMap<String,String>input) throws IOException, InterruptedException {
		ProductCatalogue1 productCatalogue1 = landingPage1.loginApplication(input.get("email"),input.get("password"));
		List<WebElement> productsList = productCatalogue1.getProductsList();
		productCatalogue1.addProductToCart(input.get("productName"));
		CartPage1 cartPage1 = productCatalogue1.goToCartPage();
		
		Boolean match = cartPage1.verifyProductDisplay(input.get("productName"));

		Assert.assertTrue(match);

		CheckOutPage1 checkOutPage1 = cartPage1.goToCheckOut();
		checkOutPage1.selectCountry(countryName);
		ConfirmationPage1 confirmationPage1 = checkOutPage1.submitOrder();
		String confirmMessage = confirmationPage1.getConfirmMessage();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	@Test(dependsOnMethods = {"submitOrder1"})
	public void orderHistory() {
		ProductCatalogue1 productCatalogue1 = landingPage1.loginApplication("sojisjohny98@gmail.com", "Soji@1234");
		OrderPage1 orderPage1 =productCatalogue1.goToOrdersPage();
		
		Assert.assertTrue(orderPage1.verifyOrderDisplay(input.get("productName")));
	}
	

	
	//Data provider with Object 2D Array
/*	@DataProvider
	public Object[][] getData() {
		return new Object[][] {{"sojisjohny98@gmail.com", "Soji@1234","ZARA COAT 3"},{"sojisjohny98@gmail.com", "Soji@1234","ADIDAS ORIGINAL"}};
*/
	//Data provider with Hashmap and return via Object 2D Array
/*	@DataProvider
	public Object[][] getData() {
		HashMap<String,String> map = new HashMap<String,String>();
		map.put("email", "sojisjohny98@gmail.com");
		map.put("password", "Soji@1234");
		map.put("productName", "ZARA COAT 3");
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email", "sojisjohny98@gmail.com");
		map1.put("password", "Soji@1234");
		map1.put("productName", "ADIDAS ORIGINAL");
		
		
		return new Object[][]{{map},{map1}};
}*/
	
	//Data provider with json to hashmap to return object array
	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String,String>>data =getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		return new Object[][]{{data.get(0)},{data.get(1)}};
}
	
}
