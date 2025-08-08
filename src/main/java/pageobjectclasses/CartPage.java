package pageobjectclasses;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	
WebDriver driver;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
    
	@FindBy(css = ".cart h3")
	List <WebElement> Cartproducts;
	
	@FindBy(xpath = "//button[normalize-space()='Buy Now']")
	WebElement chkout;
	
	
	
	public Boolean verifyProductDisplay(String productName) {
		Boolean match= Cartproducts.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		
		return match;		
	}
	
	public checkout gotocheckOut() {		
		chkout.click();
		return new checkout(driver);
		
	}

}
