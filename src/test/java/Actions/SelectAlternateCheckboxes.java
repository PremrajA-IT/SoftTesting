package Actions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectAlternateCheckboxes {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://datatables.net/extensions/select/examples/checkbox/checkbox.html");

        // Accept cookies if popup appears
        try {
            driver.findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll"))
                  .click();
        } catch (Exception e) {
            // Ignore if cookie popup not present
        }

        // Locate all checkboxes in table body
        List<WebElement> checkboxes = driver.findElements(
                By.xpath("//table[@id='example']/tbody/tr/td[1]/input[@type='checkbox']")
        );

        // Select alternate checkboxes (0, 2, 4, ...)
        for (int i = 0; i < checkboxes.size(); i++) {
            if (i % 2 == 0) {
                if (!checkboxes.get(i).isSelected()) {
                    checkboxes.get(i).click();
                }
            }
        }

        // Optional: wait to see result
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

       // driver.quit();
    }
}
