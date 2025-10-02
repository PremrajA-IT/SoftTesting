package WebElements;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.id("tabButton")).click();
		Set<String>AllWindows= driver.getWindowHandles();
		Thread.sleep(5000);
		System.out.println(AllWindows);
		String parentWindow=driver.getWindowHandle();
		
	   for(String abcd: AllWindows) {
		   driver.switchTo().window(parentWindow);
		   if(abcd.equalsIgnoreCase(parentWindow)) {
			   System.out.println("parent Id" + driver.getTitle());
		   }
		   else {
			   System.out.println(driver.getCurrentUrl());
		   }
		   
	   }
	   
	   // second way
	   driver.switchTo().window(parentWindow);
	   JavascriptExecutor jse= (JavascriptExecutor)driver;
	   jse.executeScript("document.getElmentByID('windowButton').click()");
	   Set<String> AllWindows2= driver.getWindowHandles();
	   for(int i=0; i<=AllWindows2.size();i++) {
		   System.out.println(AllWindows2);		   
		   
	   }
		 

	}

}
