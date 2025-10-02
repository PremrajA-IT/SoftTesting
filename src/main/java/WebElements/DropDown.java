package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		List<WebElement> birthMont=driver.findElements(By.xpath("//select[@aria-label=\"Month\"]/option"));
		System.out.println(birthMont.size());
		birthMont.get(3).click();
		
		// 2nd way
		WebElement bm=driver.findElement(By.xpath("//select[@aria-label='Month']"));
		Select month=new Select(bm);
		Thread.sleep(2000);
		month.selectByIndex(2);
		Thread.sleep(2000);
		month.selectByValue("10");
		System.out.println(month.getFirstSelectedOption().getText());
		
		// 3rd way
		List<WebElement> dropdown=month.getOptions();
		System.out.println(dropdown.size());
		for(int i=0;i<dropdown.size();i++) {
			if(dropdown.get(i).getText().equalsIgnoreCase("Sep")){
				dropdown.get(i).click();
			}
			System.out.println(dropdown.get(i).getText());
			
		}

	}

}
