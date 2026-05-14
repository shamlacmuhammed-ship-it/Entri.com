package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class IframeTextboxExample extends Base {

    public void iframeTextbox() {

        driver.get("https://the-internet.herokuapp.com/iframe");//open webpage

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //  switch to iframe
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));

        // Wait until textbox is visible
        WebElement textbox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("tinymce"))
        );

        // Clear using keyboard (NOT clear())
        textbox.sendKeys("\u0001"); // CTRL + A
        textbox.sendKeys("\u0008"); // BACKSPACE

        //  Enter text
        textbox.sendKeys("Hello Selenium WebDriver");

        //  Switch back
        driver.switchTo().defaultContent();

        System.out.println("Text entered successfully");
    }

    public static void main(String[] args) {
        IframeTextboxExample obj = new IframeTextboxExample();
        obj.initializeBrowser();
        obj.iframeTextbox();
        obj.browserQuit();
    }
}