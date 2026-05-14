package seleniumprograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.qabrains.com/registration");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // Wait for form
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("form")));

            // Fill form
            driver.findElement(By.xpath("//input[@type='text']")).sendKeys("John");

            Select country = new Select(driver.findElements(By.tagName("select")).get(0));
            country.selectByVisibleText("India");

            Select acc = new Select(driver.findElements(By.tagName("select")).get(1));
            acc.selectByVisibleText("Engineer");

            driver.findElement(By.xpath("//input[@type='email']"))
                  .sendKeys("john" + System.currentTimeMillis() + "@gmail.com");

            driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Password123");

            driver.findElement(By.xpath("(//input[@type='password'])[2]"))
                  .sendKeys("Password123");

            // ✅ SCROLL TO BUTTON
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,500)");

            // ✅ CLICK USING JS (bypasses overlay issue)
            js.executeScript("document.querySelector(\"button[type='submit']\").click();");

            // Wait for success
            wait.until(ExpectedConditions.urlContains("registered=true"));

            System.out.println("Redirected URL: " + driver.getCurrentUrl());

        } finally {
            driver.quit();
        }
    }
}