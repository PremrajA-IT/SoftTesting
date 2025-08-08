package pageobjectclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	public LandingPage(WebDriver driver)
	{   
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	//WebElement email=driver.findElement(By.xpath("//input[@id='userEmail']"));
	@FindBy(xpath="//input[@id='userEmail']")
	WebElement userEmail;
	
	@FindBy(xpath="//input[@id='userPassword']")
	WebElement password;
	
	@FindBy(xpath="//input[@id='login']")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errormsg;
	//.ng-tns-c4-2.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
	
	public String errorMessage() {
		 waitForWebElementToDisappear(errormsg);
		return errormsg.getText();
           
	}
	
	public productcatlog loginApplication(String email,String pass) throws InterruptedException {
		userEmail.sendKeys(email);
		password.sendKeys(pass);
		submit.click();	
		productcatlog catlog=new productcatlog(driver);
		return catlog;
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
	
	
	
}