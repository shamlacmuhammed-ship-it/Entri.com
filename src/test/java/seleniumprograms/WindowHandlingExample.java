package seleniumprograms;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		String mainwindow=driver.getWindowHandle();//store unique id of main window to string before switching
		//switch to new window
		for(String window:driver.getWindowHandles())
		{
			if(!window.equals(mainwindow))
			{
				driver.switchTo().window(window);
				break;
			}
		}
		System.out.println(driver.findElement(By.tagName("h3")).getText());
		//to close child window
		driver.close();
		//to switch back to mainwindow
		driver.switchTo().window(mainwindow);
		//to make sure reached to main window,get title 
		String Title=driver.getTitle();
		System.out.println(Title);
		driver.quit();
		
		
		}

}
