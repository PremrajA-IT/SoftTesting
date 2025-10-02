package WebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class textbox {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("asdaf");
		System.out.println(driver.findElement(By.id("email")).getAttribute("value"));
		WebDriverWait wt=new WebDriverWait(driver, Duration.ofSeconds(20));
		wt.until(ExpectedConditions.elementToBeClickable(By.id("pass"))).sendKeys("asdasd");

	}

}
