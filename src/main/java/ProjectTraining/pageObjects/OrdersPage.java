package ProjectTraining.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ProjectTraining.AbstractComponents.AbstractComponent;

public class OrdersPage extends AbstractComponent {
	
	WebDriver driver;
	
	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	
	@FindBy(css="tr.ng-star-inserted td:nth-child(3)")
	private List <WebElement> orders;
	
	public Boolean verifyOrderDisplayed(String productName) {
		Boolean orderStatus = orders.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		return orderStatus;

	
	}
	
	
	
}
