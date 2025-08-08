package Actions;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class switchtoWindow {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.TAB); // open blank tab
		Set<String>winId=driver.getWindowHandles();
		Iterator<String> id=winId.iterator();
	//driver.switchTo().window(null)
		String parentid=id.next();
		String childid=id.next();
		driver.switchTo().window(childid);
		driver.get("https://rahulshettyacademy.com/");
		String collname=driver.findElement(By.xpath("//h2[normalize-space()='Featured Courses']")).getText();
		driver.switchTo().window(parentid);
		driver.findElement(By.xpath("//div[@class='form-group']//input[@name='name']")).sendKeys(collname);
		WebElement name=driver.findElement(By.xpath("//div[@class='form-group']//input[@name='name']"));
		File file=name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("logo.png"));
	}

}
