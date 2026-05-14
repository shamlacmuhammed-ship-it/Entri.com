package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch extends GoogleBase{
	public void selectgoogleSearch() {
		
		  driver.navigate().to("https://www.google.com");
		  WebElement GoogleSearch=driver.findElement(By.name("q"));
		  GoogleSearch.sendKeys("Selenium WebDriver");
		  driver.findElement(By.name("q")).submit();
	}
	
	

	public static void main(String[] args) {
		
		GoogleSearch gs=new GoogleSearch();
		gs.initializeBrowser();
		gs.selectgoogleSearch();
		gs.browserQuit();
		
	}
}

