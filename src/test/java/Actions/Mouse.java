package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Actions a=new Actions(driver);
	   // 1]  a.moveToElement(driver.findElement(By.xpath("//div[@id='nav-link-accountList']//a[1]"))).build().perform();
		WebElement move=driver.findElement(By.xpath("//div[@id='nav-link-accountList']//a[1]"));
		a.moveToElement(move).build().perform();
		a.moveToElement(driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"))).click().keyDown(Keys.SHIFT).sendKeys("india").build().perform();		
		a.moveToElement(move).contextClick().build().perform();
		

	}

}
