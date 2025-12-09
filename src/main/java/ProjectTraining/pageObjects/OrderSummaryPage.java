package ProjectTraining.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ProjectTraining.AbstractComponents.AbstractComponent;

public class OrderSummaryPage extends AbstractComponent {
	
	WebDriver driver;
	
	public OrderSummaryPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="label.ng-star-inserted")
	private WebElement orderNumber;
	
	@FindBy(css=".hero-primary")
	private WebElement confirmationMessage;
	
	//PageFactory
	
	public void fetchOrderNumber() {
		System.out.println(orderNumber.getText());
	}
	
	public String retrieveConfirmationMessage() {
		return(confirmationMessage).getText();

	}
	
	
}
