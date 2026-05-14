package seleniumprograms;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	
	WebDriver driver;//globally declared
	
	public void initializeBrowser() {
		driver=new ChromeDriver();//to get fresh chrome browser for each test
		driver.get("http://selenium.qabible.in/simple-form-demo.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//implicite wait
		
		driver.manage().window().maximize();//to enlarge window size
	}
	
	public void browserQuit() {
		driver.quit();//driver.close();
	}
	


public static void main(String args[]) {
	Base base=new Base();
	base.initializeBrowser();
	base.browserQuit();
}
	
	

}
