package ProjectTraining.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ProjectTraining.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	
	@FindBy(id="userEmail")
	private WebElement userEmail;

	@FindBy(id="userPassword")
	private WebElement userPassword;

	@FindBy(id="login")
	private WebElement btnLogin;
	
	@FindBy(css="[class*='flyInOut']")
	private WebElement errorLogin;
		
	//Action method
	public ProductCatalogue loginToApplication(String email, String password) {
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		waitForWebElementToBeClickable(btnLogin);
		//btnLogin.click();
		
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", btnLogin);

		return new ProductCatalogue(driver);
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");		
	}
	
	public String getErrorMessage() {
		waitForWebElementToAppear(errorLogin);
		return errorLogin.getText();
	}

}
