package ProjectTraining.Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import ProjectTraining.TestComponents.BaseTest;
import ProjectTraining.TestComponents.Retry;
import ProjectTraining.pageObjects.CartPage;
import ProjectTraining.pageObjects.OrderSummaryPage;

public class ErrorValidationsTest extends BaseTest {
	
	@Test (groups = {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException 
	{
		landingPage.loginToApplication("anjana.herkal@gmail.com", "Folsom@202");		
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());	
	}
	
	@Test
	public void productErrorValidation() throws IOException {
	// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		landingPage.loginToApplication("anjana.herkal@gmail.com", "Folsom@2021")
					.addProductToCart(productName)
					.goToCartPage();
		CartPage cartPage = new CartPage(driver);
		Boolean status = cartPage.verifyProductsInCart("ZARA COAT 33");
		Assert.assertFalse(status);
	}

}


