package Actions;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class filterSearch {
				
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();																								
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys("R");
		List<WebElement> vaggies=driver.findElements(By.xpath("//tr/td[1]")); // 5 items
		List<WebElement>searchItem=vaggies.stream().filter(vegg->vegg.getText().contains("Rice")).collect(Collectors.toList()); //1 item
		//Assert.assertEquals(vaggies.size(), searchItem.size());
		for(int i=0;i<vaggies.size();i++) {
			System.out.println(vaggies.get(i).getText());
		}
		
	} 

}
