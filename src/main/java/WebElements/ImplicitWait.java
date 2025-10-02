package WebElements;

import java.sql.Time;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("Selenium");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        List<WebElement> autosugg=driver.findElements(By.xpath("//li[@role='presentation']"));
        for(int i=0;i<autosugg.size();i++) {
        	System.out.println(autosugg.get(i).getText());  
        	if(autosugg.get(i).getText().equalsIgnoreCase("selenium download")) {
        		autosugg.get(i).click();
        	}
        }
	}

}
