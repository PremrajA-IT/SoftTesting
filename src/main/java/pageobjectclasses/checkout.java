package pageobjectclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.AbstractComponent;

public class checkout extends AbstractComponent {
	WebDriver driver;

	public checkout(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	WebElement country;

	@FindBy(xpath =  "//a[normalize-space()='Place Order']")
	WebElement submit;

	@FindBy(xpath = "//div[@class='payment__shipping']//button[2]")
	WebElement selectcountry;

	By result = By.cssSelector(".ta-results");

	public void selectCOuntry(String countryName) throws InterruptedException {
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		//waitForElementToAppear(By.cssSelector("result"));
		Thread.sleep(5000);
		selectcountry.click(); 
		Thread.sleep(5000);
	
	}
	public conformationpage submittheOrder()
	{
		submit.click();
		return new conformationpage(driver);
		
	}
	
	
	
}
