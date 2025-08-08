package pageobjectclasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.AbstractComponent;

public class productcatlog extends AbstractComponent
{
	WebDriver driver;   // local variable
	
	public productcatlog(WebDriver driver){  // here we create constructor for calling driver from other class
		//initializing driver 	
		super(driver);
		this.driver=driver;   // here we pass the other class driver to current class driver by using this keyword.
	    PageFactory.initElements(driver, this);
	} 
	
	@FindBy(css = ".mb-3")
	List <WebElement> products;  // multiple entries
	
	@FindBy(css = ".ng-animating")
	WebElement spinner;
	
	
	
	By product1=By.cssSelector(".mb-3");
	
	By addtoCart=By.cssSelector(".w-10:last-of-type");
	By tostmsg=By.cssSelector("#toast-container");
	
	
	public List<WebElement> getProductList() {
		waitForElementToAppear(product1);
		return products;
	}
	public WebElement getproductByName(String productName) {
		WebElement prod = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))
				.findFirst().orElse(null);
		return prod;
	}
       public void addproductToCart(String productName) {
    	   WebElement prod=   getproductByName(productName);
    	  prod.findElement(addtoCart).click();
    	  waitForElementToAppear(tostmsg);
    	  waitForElementToDisappear(spinner);
    	  
       }
}