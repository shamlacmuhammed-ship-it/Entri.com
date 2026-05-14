package seleniumprograms;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VerifyPageTitle {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            // Step 1: Open URL
            driver.get("https://practice.qabrains.com/registration");

            // Step 2: Wait for page load
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlContains("registration"));

            // Step 3: Get title
            String actualTitle = driver.getTitle();
            String expectedTitle = "QA Practice Site";

            // Step 4: Validate
            if (actualTitle.equals(expectedTitle)) {
                System.out.println("Page Title = \"" + actualTitle + "\"");
                System.out.println("Test Result: PASS");
            } else {
                System.out.println("Test Result: FAIL");
                System.out.println("Expected: " + expectedTitle);
                System.out.println("Actual: " + actualTitle);
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}