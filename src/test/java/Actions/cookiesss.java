package Actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cookiesss {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().window().maximize();
		//driver.manage().deleteAllCookies();
		driver.manage().deleteCookieNamed("asdf");
		// driver.manage().addCookie("asdadaf");
		
	}
}
