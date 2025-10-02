package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPortal {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));// implicit wait
		driver.findElement(By.id("inputUsername")).sendKeys("asdad");
		driver.findElement(By.name("inputPassword")).sendKeys("asdas");
		// css selector --------  tagname.className
		// 
		driver.findElement(By.cssSelector("button.submit")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("asdad");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("lasdd");
		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("lasdd");

		driver.findElement(By.xpath("//button[normalize-space()='Reset Login']")).click();
		Thread.sleep(3000);
		String s1=driver.findElement(By.cssSelector("p.infoMsg")).getText();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Go to Login']")).click();
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button.submit")).click();
		////button[normalize-space()='Sign In']
	}
}
