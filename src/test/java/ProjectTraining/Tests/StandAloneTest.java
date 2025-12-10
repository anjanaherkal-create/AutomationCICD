package ProjectTraining.Tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import ProjectTraining.pageObjects.LandingPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//new comments are added
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
			
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		
		driver.findElement(By.id("userEmail")).sendKeys("anjana.herkal@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Folsom@2021");
		driver.findElement(By.id("login")).click();

		//Explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-body")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".card-body")); //mb-3
		//products.stream().forEach(s->s.findElement(By.tagName("h5")).getText().contains("")
				
		WebElement prod = products.stream().filter(product->product.findElement(By.tagName("b")).getText().
				equalsIgnoreCase(productName)).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector("button:last-of-type")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating")))); //Loading icon
		
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> productsInCart = driver.findElements(By.cssSelector(".cartSection h3"));
		
		Boolean cartStatus = productsInCart.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		
		Assert.assertTrue(cartStatus);
		
		
		/*Traditional loops code for above streams alternative
		for(WebElement prodInCart : productsInCart) {
			if (prodInCart.getText().equals(productName)) {
				cartStatus = true;
			}
		}
		
		Assert.assertTrue(cartStatus);
		
		for(int i =0;i<productsInCart.size();i++) {
			if(productsInCart.get(i).getText().equals(productName)) {
				cartStatus = true;
			}
		}
		
		Assert.assertTrue(cartStatus);*/

		driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();
		
		driver.findElement(By.cssSelector("input[placeholder*='Country']")).sendKeys("Ind");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-item span")));
		
		List<WebElement> countries = driver.findElements(By.cssSelector(".ta-item span"));
		
		WebElement countryName = countries.stream().filter(country->country.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		
		countryName.click();	
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Place Order ']")));
			
		WebElement placeOrderLink = driver.findElement(By.xpath("//a[text()='Place Order ']"));
		
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].scrollIntoView(true);",placeOrderLink);
		
		//placeOrderLink.click();
		
		Actions a = new Actions(driver);
		a.moveToElement(placeOrderLink).click().build().perform();
		
		System.out.println(driver.findElement(By.cssSelector("label.ng-star-inserted")).getText());
		
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	}

}
