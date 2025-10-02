package WebElements;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadPropertiesFile {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		
		File src=new File("C:\\Software_Testing\\SoftTesting\\config.properties");
		FileInputStream fis1=new FileInputStream(src);
		// create properties class object
		Properties p1= new Properties();
		p1.load(fis1);
		driver.get(p1.getProperty("URL1"));
		
		
		

	}

}
