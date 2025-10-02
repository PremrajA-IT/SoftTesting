package WebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Alert3 {

	public static void main(String[] args) throws InterruptedException {
	  WebDriver driver= new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://demoqa.com/alerts");
	  driver.manage().window().maximize();
	  Thread.sleep(10000);
      driver.findElement(By.xpath("//button[@id='alertButton']")).click();
      Thread.sleep(3000);
     System.out.println( driver.switchTo().alert().getText());
     driver.switchTo().alert().accept(); 
     
	}

}
