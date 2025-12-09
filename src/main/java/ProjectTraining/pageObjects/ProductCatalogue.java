package ProjectTraining.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ProjectTraining.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	
	@FindBy(css=".card-body")
	private List <WebElement> products;
	
	@FindBy(css=".ng-animating")
	private WebElement spinner1;
	
	@FindBy(css=".ngx-spinner-overlay")
	private WebElement spinner2;
	
	By productsLocator = By.cssSelector(".card-body");
	By addToCartlocator = By.cssSelector("button:last-of-type");
	By toastMessagelocator = By.id("toast-container");

	//Action methods
	private List<WebElement> getProductsList() {
		waitForElementToAppear(productsLocator);
		return products;
	}
	
	private WebElement getProductByName(String productName) {
		WebElement prod = getProductsList().stream().filter(product->product.findElement(By.tagName("b")).getText().
				equalsIgnoreCase(productName)).findFirst().orElse(null);

		return prod;
	}
	
	public AbstractComponent addProductToCart(String productName) {
		WebElement prod = getProductByName(productName);
		waitForElementToDisappear(spinner1);
		prod.findElement(addToCartlocator).click();
		waitForElementToAppear(toastMessagelocator);
		waitForElementToDisappear(spinner1);
		waitForElementToDisappear(spinner2);
		return new AbstractComponent(driver);

	}
}
