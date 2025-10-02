package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		driver.findElement(By.xpath("//input[@value='1']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='2']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='-1']")).click();
		
		// 2nd way
		List<WebElement> radios=driver.findElements(By.xpath("//label[@class='_58mt']"));
		String expResult="male";
		for(int i=0;i<radios.size();i++) {
			if(radios.get(i).getText().equalsIgnoreCase(expResult)) {
				radios.get(i).click();
				System.out.println("clicked");
			}
			
			
			
			
		}

	}

}
