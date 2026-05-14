package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchAutomation {
	
	WebDriver driver;

    // Method to launch browser
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        
    }
    // Method to perform actions
    public void googleSearch() {
    	WebElement GoogleSearch=driver.findElement(By.name("q"));
    	GoogleSearch.sendKeys("Selenium Webdriver");
    	driver.findElement(By.name("q")).submit();
    }
    
//Method to close browser
    public void closeBrowser() {
    	driver.quit();
    }
	public static void main(String[] args) {
		GoogleSearchAutomation gs=new GoogleSearchAutomation();
		gs.setup();
		gs.googleSearch();
		gs.closeBrowser();
	}

}
