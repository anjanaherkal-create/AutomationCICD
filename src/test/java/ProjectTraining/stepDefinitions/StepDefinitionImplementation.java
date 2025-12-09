package ProjectTraining.stepDefinitions;

import java.io.IOException;

import org.testng.Assert;

import ProjectTraining.AbstractComponents.AbstractComponent;
import ProjectTraining.TestComponents.BaseTest;
import ProjectTraining.pageObjects.CartPage;
import ProjectTraining.pageObjects.LandingPage;
import ProjectTraining.pageObjects.OrderSummaryPage;
import ProjectTraining.pageObjects.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest{
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public OrderSummaryPage orderSummaryPage;
	
	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() throws IOException
	{
		landingPage = launchApplication();
	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String username, String password)
	{
		productCatalogue = landingPage.loginToApplication(username, password);
	}
	
	@When("^I add product (.+) to the cart$")
	public void i_add_product_to_the_cart(String productName)
	{
		productCatalogue.addProductToCart(productName);

	}
	
	@When("^I checkout (.+) and submit the order$")
	public void i_checkout_and_submit_the_order(String productName)
	{
		productCatalogue.goToCartPage();
		
		CartPage cartPage = new CartPage(driver);
		Boolean status = cartPage.verifyProductsInCart(productName);
		Assert.assertTrue(status);
		orderSummaryPage = cartPage.goToCheckOut().selectCountry("india").placeOrder();	
	}
	
	@Then("{string} message is displayed on Confirmation page")
	public void message_is_displayed_on_Confirmation_page(String expectedMessage)
	{
		String confirmMessage = orderSummaryPage.retrieveConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(expectedMessage));
		driver.close();

	}
	
	@Then("{string} message is displayed")
	public void message_is_displayed(String expectedErrorMessage) 
	{
		Assert.assertEquals(landingPage.getErrorMessage(),expectedErrorMessage);		
		driver.close();
	}
}