package pageobjectclasses;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Login {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("arupremraj@gmail.com");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Prem@2625");
		driver.findElement(By.xpath("//input[@id='login']")).click();		
		Thread.sleep(3000);
      		
	     List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	      String productName="IPHONE 13 PRO";	
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("IPHONE 13 PRO"))
				.findFirst().orElse(null);
			prod.findElement(By.cssSelector(".w-10:last-of-type")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		Thread.sleep(3000);
		driver.findElement(By.xpath("//body//app-root//app-sidebar//li[4]")).click();

		List<WebElement> cartproduct = driver.findElements(By.cssSelector(".cart h3"));

		boolean match = cartproduct.stream().anyMatch(cartpro -> cartpro.getText().equalsIgnoreCase("IPHONE 13 PRO"));
		Assert.assertTrue(match);
		driver.findElement(By.xpath("//button[normalize-space()='Checkout']")).click();

		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "India").build().perform();
		Thread.sleep(3000);
		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ta-results")));
		driver.findElement(By.xpath("//body//app-root//button[2]")).click();

		driver.findElement(By.xpath("//a[normalize-space()='Place Order']")).click();

		String result = driver.findElement(By.xpath("//h1[normalize-space()='Thankyou for the order.']")).getText();
		Assert.assertTrue(result.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
	}
}
