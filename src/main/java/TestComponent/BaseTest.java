package TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pageobjectclasses.LandingPage;

public class BaseTest {
	public WebDriver driver;
    public LandingPage landingpage;
	public WebDriver InitialiseDriver() throws IOException {
		Properties prop = new Properties(); // to read property
	//	FileInputStream fis = new FileInputStream("/SoftTesting/src/main/java/properiesFiles/GlobalData.properties");
		 FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//properiesFiles//GlobalData.properties");
		prop.load(fis);
		String BrowserName = prop.getProperty("browser");

		if (BrowserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver(); 

		} else if (BrowserName.equalsIgnoreCase("msedge")) {

			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
	public List<HashMap<String,String>> getDataJsontoMap(String Filepath) throws IOException
	{
		
	String jsonContent=	FileUtils.readFileToString(new File(Filepath),StandardCharsets.UTF_8);
	
	ObjectMapper mapper=new ObjectMapper();
	List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
	return data;
	}
	// screenshot method
/*	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty(("user.dir") +"//reports//" + testCaseName +".png");
		
		
	} */
	   public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
	        // Create reports directory if it doesn't exist
	        File reportsDir = new File(System.getProperty("user.dir") + "//reports");
	        if (!reportsDir.exists()) {
	            reportsDir.mkdirs();
	        }

	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File source = ts.getScreenshotAs(OutputType.FILE);
	        String destinationPath = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	        FileUtils.copyFile(source, new File(destinationPath));
	        return destinationPath;
	    }
	
	
   @BeforeMethod(alwaysRun = true)
	public LandingPage LaunchApplication() throws IOException {
		 driver=InitialiseDriver();
		  landingpage=new LandingPage(driver);
		  landingpage.goTo();
		return landingpage; 
	}
   public void teardown() {
	   driver.close();
   }
}
