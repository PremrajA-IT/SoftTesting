package Reusable;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pageobjectclasses.checkout;

public class OrderPage extends AbstractComponent{
	
	
public OrderPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
WebDriver driver;
	    
	@FindBy(css = "tr td:nth-child(3)")
	List <WebElement> OrderproductNames;
		
	public Boolean verifyOrderDisplay(String productName) {
		Boolean match= OrderproductNames.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));		
		return match;
	}
	
	
}
