package seleniumprograms;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

public class RegistrationTest2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practice.qabrains.com/registration");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Wait for page load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("form")));

            // Name
            driver.findElement(By.id("name")).sendKeys("Test User");

            // Email
            driver.findElement(By.id("email")).sendKeys("testuser123@gmail.com");

            // Password
            driver.findElement(By.id("password")).sendKeys("Password123");

            // ✅ FIXED: Confirm Password (correct locator)
            WebElement confirmPassword = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("confirmPassword"))
            );
            confirmPassword.sendKeys("Password123");

            // Country dropdown
            Select country = new Select(driver.findElement(By.id("country")));
            country.selectByVisibleText("India");

            // Submit
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            // Wait for success (URL change)
            wait.until(ExpectedConditions.urlContains("success"));

            System.out.println("Registration Successful!");
            System.out.println("Current URL: " + driver.getCurrentUrl());

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        }

        driver.quit();
    }
}