package Reusable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageobjectclasses.CartPage;

public class AbstractComponent {
	WebDriver driver;
	
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//body//app-root//app-sidebar//li[4]")
	WebElement addcartbtn;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement orderbtn;
	
	public void waitForElementToAppear(By findElem) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findElem));
	}
	
	public void waitForElementToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
		
	}
	
	public void waitForWebElementToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	 public CartPage gotoCartpage() {
		 		 addcartbtn.click();
		 		CartPage cartpage=new CartPage(driver);
		 		return cartpage;
	 }
	 
	 public OrderPage gotoOrderpage() {
		 orderbtn.click();
		 OrderPage orderpage=new OrderPage(driver);
		 return orderpage;
	 }
	 
	
}
