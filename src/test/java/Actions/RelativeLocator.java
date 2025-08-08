package Actions;

import static org.openqa.selenium.support.locators.RelativeLocator.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class RelativeLocator {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		WebElement nameBox=driver.findElement(By.xpath("//div[@class='form-group']//input[@name='name']"));
		  System.out.println(driver.findElement(with(By.tagName("label")).above(nameBox)).getText());
		
		
		//WebElement nameEditBox =driver.findElement(By.cssSelector("[name='name']"));
		//System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());
		
		
	}
	

}
