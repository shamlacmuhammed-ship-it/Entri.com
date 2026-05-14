package seleniumprograms;

import java.io.File;



import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;

public class ScreenShotExample {
	
	public void googlescreenshots() throws IOException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		//to take screen shot
		TakesScreenshot ts=(TakesScreenshot)driver;//interface(convert driver type to TakeScreenshot type-type casting)
		File src=ts.getScreenshotAs(OutputType.FILE);
		File des=new File("C:\\Users\\ACER\\Documents\\ScreenShots\\google.png");
		FileUtils.copyFile(src, des);//to store file to the destination
		System.out.println("Take screenshot successfully");
		driver.quit();

}


	public static void main(String[] args) throws IOException {
		ScreenShotExample se=new ScreenShotExample();
		se.googlescreenshots();
		
		
	}
}	