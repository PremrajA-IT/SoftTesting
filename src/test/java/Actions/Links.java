package Actions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		
      WebElement footer=  driver.findElement(By.xpath("//div[@id='gf-BIG']"));
      System.out.println(footer.findElements(By.tagName("a")).size());
      
      // click on multiple Links
      WebElement clkLnk= driver.findElement(By.xpath("//tbody/tr/td[1]/ul[1]")); // all element from this section stored in clkLink
     System.out.println(clkLnk.findElements(By.tagName("a")).size()); // here all link size printed
      for(int i=1;i<clkLnk.findElements(By.tagName("a")).size();i++)  // 
      {
    	 String ClickLink= Keys.chord(Keys.CONTROL,Keys.ENTER); 
    	  clkLnk.findElements(By.tagName("a")).get(i).sendKeys(ClickLink);
    	 
      }  Thread.sleep(4000);
    	  Set<String>abc=driver.getWindowHandles();
    	  Iterator<String> it = abc.iterator();
    	 while(it.hasNext())
    	 {
    		 driver.switchTo().window(it.next());
    		 System.out.println(driver.getTitle());
    	 }
      }
	}

