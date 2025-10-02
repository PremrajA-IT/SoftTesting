package WebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseSimulation {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com/mobile-phones-store?param=4111&fm=neo%2Fmerchandising&iid=M_935ce96c-c2ff-48cd-8e13-1b9819b3f63d_1_X1NCR146KC29_MC.AH1NTIJZ241Z&otracker=hp_rich_navigation_2_1.navigationCard.RICH_NAVIGATION_Mobiles%2B%26%2BTablets_AH1NTIJZ241Z&otracker1=hp_rich_navigation_PINNED_neo%2Fmerchandising_NA_NAV_EXPANDABLE_navigationCard_cc_2_L0_view-all&cid=AH1NTIJZ241Z");
		WebElement TVs=driver.findElement(By.xpath("//*[text()='TVs & Appliances']"));
		Actions act=new Actions(driver);
		act.moveToElement(TVs).build().perform();
	Thread.sleep(2000);
		
		WebElement Men=driver.findElement(By.xpath("//*[text()='Men']"));
	   act.moveToElement(Men).build().perform();
	   Thread.sleep(2000);
	   act.contextClick(TVs);
	   act.sendKeys(Keys.ENTER);
		
	    
		
		
		
	}

}
