package seleniumprograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExpliciteWaitExample {

	public static void main(String[] args) throws InterruptedException {
	     WebDriver driver=new ChromeDriver();
	     driver.get("http://the-internet.herokuapp.com/dynamic_controls");
	     driver.findElement(By.xpath("//button[text()='Enable']")).click();
	     WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='message']")));
	     WebElement Text= driver.findElement(By.xpath("//p[@id='message']"));
	     System.out.println(Text.getText());
	     Thread.sleep(2000);
	     driver.quit();
	     
         
	}

}
