package Actions;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Animal");
		List <WebElement> lst=driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		//System.out.println(lst.get(1));

		for(WebElement option : lst) 
        {
            if(option.getText().equalsIgnoreCase("animals name")) 
            {
                option.click();
                break;
            }
        }

	}}