package Actions;

import java.net.HttpURLConnection;
import java.net.URL; // ✅ Corrected import

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLink {

    public static void main(String[] args) throws Exception { // ✅ Declare exception
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Get href attribute of the SoapUI link
        String url = driver.findElement(By.xpath("//a[normalize-space()='SoapUI']")).getAttribute("href");

        // Create connection to check HTTP status
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("HEAD");
        conn.connect();

        // Get response code
        int resp = conn.getResponseCode();
        System.out.println("Response Code: " + resp);

        // Close the browser
        driver.quit();
    }
}
