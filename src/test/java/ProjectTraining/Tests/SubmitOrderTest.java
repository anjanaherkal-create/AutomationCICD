package ProjectTraining.Tests;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ProjectTraining.TestComponents.BaseTest;
import ProjectTraining.pageObjects.CartPage;
import ProjectTraining.pageObjects.LandingPage;
import ProjectTraining.pageObjects.OrderSummaryPage;
import ProjectTraining.pageObjects.OrdersPage;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	
	@Test (dataProvider="getData", groups = {"Purchase"})
	public void placeOrder(HashMap <String, String> input) throws IOException {
	// TODO Auto-generated method stub
	
		String countryNameInput = "India";
		
		landingPage.loginToApplication(input.get("email"), input.get("password"))
		.addProductToCart(input.get("product"))
		.goToCartPage();
		
		CartPage cartPage = new CartPage(driver);
		Boolean status = cartPage.verifyProductsInCart(input.get("product"));
		Assert.assertTrue(status);
		cartPage.goToCheckOut()
				.selectCountry(countryNameInput)
				.placeOrder()
				.fetchOrderNumber();
		
		String confirmMessage = new OrderSummaryPage(driver).retrieveConfirmationMessage();
		
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	}
	
	@Test (dependsOnMethods = {"placeOrder"})
	public void OrderHistoryTest() {
		landingPage.loginToApplication("anjana.herkal@gmail.com", "Folsom@2021")
					.goToOrdersPage();
		OrdersPage ordersPage = new OrdersPage(driver);
		Assert.assertTrue(ordersPage.verifyOrderDisplayed(productName));
		
		
	}

	@DataProvider
	public Object[][] getData() throws IOException
	{	
		//JSON data
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\ProjectTraining\\TestData\\PurchaseOrder.json");
		return new Object [][] {{data.get(0)},{data.get(1)}};		
	}
	
	/*@DataProvider //Hardcoded data in test
	public Object[][] getData(){
		return new Object[][] {{"anjana.herkal@gmail.com", "Folsom@2021", "ZARA COAT 3"},{"kunal.pillai@gmail.com","Test@1234", "ADIDAS ORIGINAL"}};
	}
	*/
	
	
	//HashMap from hardcoded data
	/*		
    HashMap <String, String> objMap = new HashMap<String, String>();
	objMap.put("email", "anjana.herkal@gmail.com");
	objMap.put("password", "Folsom@2021");
	objMap.put("product", "ZARA COAT 3");
	
	HashMap <String, String> objMap1 = new HashMap<String, String>();
	objMap1.put("email", "kunal.pillai@gmail.com");
	objMap1.put("password", "Test@1234");
	objMap1.put("product", "ADIDAS ORIGINAL");
	
	//return new Object[][] { {objMap}, {objMap1} };	

*/

}

