package seleniumprograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitSamples extends Base{

	public void waitExamples() {
		driver.navigate().to("http://selenium.qabible.in/simple-form-demo.php");
		WebElement EnterMessageTextField=driver.findElement(By.xpath("//input[@id='single-input-field']"));
		EnterMessageTextField.sendKeys("Hai");
		WebElement ShowMessageButton=driver.findElement(By.xpath("//button[@id='button-one']"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));//explicite wait
		wait.until(ExpectedConditions.elementToBeClickable(ShowMessageButton));
		ShowMessageButton.click();
		WebElement YourMessage=driver.findElement(By.xpath("//div[@id='message-one']"));
		String MessageText=YourMessage.getText();
		System.out.println(MessageText);
	}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		WaitSamples waitsamples=new WaitSamples();
		waitsamples.initializeBrowser();
		waitsamples.waitExamples();
		waitsamples.browserQuit();

	}

}
