package ProjectTraining.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ProjectTraining.AbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	
	@FindBy(css="input[placeholder*='Country']")
	private WebElement lstCountry;
	
	@FindBy(css=".ta-item span")
	private List<WebElement> countries;
	
	@FindBy(xpath="//a[text()='Place Order ']")
	private WebElement placeOrder;
	
	By countriesLocator = By.cssSelector(".ta-item span");
	By placeOrderLocator = By.xpath("//a[text()='Place Order ']");
	
	public CheckOutPage selectCountry(String countryNameInput) {
		lstCountry.sendKeys("Ind");
		waitForElementToAppear(countriesLocator);		
		WebElement countryName = countries.stream().filter(country->country.getText().equalsIgnoreCase(countryNameInput)).findFirst().orElse(null);		
		countryName.click();	
		return new CheckOutPage(driver);
	}
	
	public OrderSummaryPage placeOrder() {
		waitForElementToAppear(placeOrderLocator);			
		Actions a = new Actions(driver);
		a.moveToElement(placeOrder).click().build().perform();
		return new OrderSummaryPage(driver);
	}
	
	
}
