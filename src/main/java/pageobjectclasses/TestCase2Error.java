package pageobjectclasses;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import TestComponent.BaseTest;
import TestComponent.RetryFail;

public class TestCase2Error  extends BaseTest {
     @Test(retryAnalyzer = RetryFail.class)
     public void testcaseerror() throws IOException, InterruptedException {
		landingpage.goTo();
		productcatlog catlog=landingpage.loginApplication("aruprem@gmail.com", "Prem@2625");
	Assert.assertEquals("Incorrect email or password. 1234", landingpage.errorMessage());                  		
    }
}
