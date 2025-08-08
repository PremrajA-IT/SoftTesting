package pageobjectclasses;

import javax.security.auth.callback.ConfirmationCallback;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.AbstractComponent;

public class conformationpage  extends AbstractComponent {
	WebDriver driver;

	public conformationpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h1[normalize-space()='Thankyou for the order.']")
	WebElement conrfmationmsg ;
	
	public String verifymsg(){
	return 	 conrfmationmsg.getText();
}
}
