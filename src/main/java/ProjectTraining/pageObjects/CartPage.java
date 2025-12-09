package ProjectTraining.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ProjectTraining.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	
	@FindBy(css=".cartSection h3")
	private List <WebElement> productsInCart;
	
	@FindBy(xpath="//li[@class='totalRow']/button")
	private WebElement btnCheckout;
	
	public Boolean verifyProductsInCart(String productName) {
		Boolean cartStatus = productsInCart.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		return cartStatus;
	}
	
	public CheckOutPage goToCheckOut() {
		btnCheckout.click();	
		return new CheckOutPage(driver);
	}
	
	
}
