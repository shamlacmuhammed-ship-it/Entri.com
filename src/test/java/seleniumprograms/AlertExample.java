package seleniumprograms;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {

	public static void main(String[] args) {
		 // Launch Chrome Browser
        WebDriver driver = new ChromeDriver();
        
        // Open Demo Page (Alert Example)
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        
        // Click button to trigger alert
        WebElement JsAlert=driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
        JsAlert.click();
        
        // Switch to Alert
        String alertText = driver.switchTo().alert().getText();
        System.out.println(alertText);
        
        // Accept the alert
        driver.switchTo().alert().accept();
        
        // Print message in console
        System.out.println("Alert Accepted Successfully");
        
        // Close browser
        driver.quit();


	}

}
