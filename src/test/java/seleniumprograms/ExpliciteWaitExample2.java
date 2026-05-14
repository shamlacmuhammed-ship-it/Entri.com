package seleniumprograms;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExpliciteWaitExample2 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for username field and enter value
        WebElement username = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("username"))
        );
        username.sendKeys("student");

        // Wait for password field and enter value
        WebElement password = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("password"))
        );
        password.sendKeys("Password123");

        // Wait until login button is clickable
        WebElement loginBtn = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("submit"))
        );

        // Click login
        loginBtn.click();

        driver.quit();
    }
}