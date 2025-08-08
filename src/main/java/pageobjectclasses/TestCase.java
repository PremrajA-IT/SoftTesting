package pageobjectclasses;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Reusable.OrderPage;
import TestComponent.BaseTest;

public class TestCase  extends BaseTest {
    
	String prodName= "IPHONE 13 PRO";
	@Test(dataProvider = "getData",groups= {"purchase"})
     //public void testcase(String email , String password,String product) throws IOException, InterruptedException 
	 public void testcase(HashMap<String, String> input) throws IOException, InterruptedException
	{
//	public static void main(String[] args) throws InterruptedException 
	/*	WebDriver driver = new ChromeDriver();		
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); */
		
		//LandingPage landingPage=new LandingPage(driver);
    //	LandingPage landingpage= LaunchApplication();
		landingpage.goTo();
	//	productcatlog catlog=landingpage.loginApplication(email, password);
		productcatlog catlog=landingpage.loginApplication(input.get("email"), input.get("password"));
	//	productcatlog catlog=new productcatlog(driver);
		List<WebElement>prod=catlog.getProductList();
		
		String countryName="India";
		catlog.addproductToCart(input.get("product"));
		
      	CartPage cartpage =catlog.gotoCartpage();
      //	CartPage cartpage=new CartPage(driver);  	
      	Boolean match= 	cartpage.verifyProductDisplay(input.get("product"));
      		
		Assert.assertTrue(match);
		checkout checkout=cartpage.gotocheckOut();
		checkout.selectCOuntry(countryName);
		Thread.sleep(5000);
		conformationpage conformationpage=checkout.submittheOrder();	
		String Confirmmsg = conformationpage.verifymsg();
		Assert.assertTrue(Confirmmsg.equalsIgnoreCase("Thankyou for the order."));
	//	driver.close(); 
     }	
     @Test(dependsOnMethods= {"testcase"})
     public void OrderHistory() throws InterruptedException {   	 
    	 productcatlog catlog=landingpage.loginApplication("arupremraj@gmail.com", "Prem@2625");  	 
    	OrderPage orderspage= catlog.gotoOrderpage();
    	Assert.assertTrue(orderspage.verifyOrderDisplay(prodName));    	 
     }
     @DataProvider
     public Object[][] getData() throws IOException {
    	
         List <HashMap<String,String>> data= getDataJsontoMap(System.getProperty("user.dir") +"//src//test//java//TestingDataprovider//PurchaseOrder.json");
      return new Object[][]  {{data.get(0)},{data.get(1)}};	 
     }   
}
/*
@DataProvider 
public Object[][] getDate() {
	 HashMap<String,String> map=new HashMap<String,String>();
	 map.put("email", "arupremraj@gmail.com");
    map.put("password", "Prem@2625");
    map.put("product", "IPHONE 13 PRO");        
    
    HashMap<String,String> map2=new HashMap<String,String>();
    map2.put("email", "arupremraj@gmail.com");
    map2.put("password", "Prem@2625");
    map2.put("product","ADIDAS ORIGINAL");
     
 return new Object[][]  {{map},{map2}};	 
} 
*/

// return new Object[][]  {{"arupremraj@gmail.com","Prem@2625","IPHONE 13 PRO"},{"arupremraj@gmail.com","Prem@2625","ADIDAS ORIGINAL"}}; 
