package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {


	public static void main(String[] args) throws InterruptedException {
		String monthNO="6";
		String date="5";
		String year="2027";
		WebDriver driver =new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//button[@class='react-date-picker__calendar-button react-date-picker__button']//*[name()='svg']")).click();
		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[@class='react-calendar__navigation__label__labelText react-calendar__navigation__label__labelText--from']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@class='react-calendar__navigation__label__labelText react-calendar__navigation__label__labelText--from']")).click();
	//	driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[normalize-space()='"+year+"']")).click();
		//Thread.sleep(5000);
		driver.findElements(By.cssSelector(".react-calendar__tile react-calendar__year-view__months__month")).get(Integer.parseInt(monthNO)).click();
		driver.findElement(By.xpath("//abbr[@aria-label='"+date+"']")).click();
	

	}

}
