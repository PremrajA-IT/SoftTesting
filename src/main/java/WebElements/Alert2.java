package WebElements;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoqa.com/browser-windows");
		Thread.sleep(5000);
		driver.findElement(By.id("tabButton")).click();
		Set<String> allWindowsId=driver.getWindowHandles();
		String parentid=driver.getWindowHandle();
		
		
		
	}

}
