package seleniumprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleBase {
	WebDriver driver;
	public void initializeBrowser() {
		 // Step 1: Launch Chrome browser	
		driver=new ChromeDriver();
		
		 // Step 2: Open Google website
        driver.get("https://www.google.com");
        driver.manage().window().maximize();//to enlarge window size
		
	}
	public void browserQuit()
	{
		driver.quit();
	}
	

	public static void main(String[] args) {
		GoogleBase base=new GoogleBase();
		base.initializeBrowser();
		base.browserQuit();
		
        
	}

	}


