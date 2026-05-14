package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AlertPrograms extends Base {
	public void alertSamples() {
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement SimpleAlertButton=driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		SimpleAlertButton.click();
		//to handle alert
		String alertText=driver.switchTo().alert().getText();//take text
		System.out.println(alertText);
		//to accept alert
		driver.switchTo().alert().accept();
		//to handle confirmation alert
		WebElement ConfirmationAlertButton=driver.findElement(By.xpath("//button[@class='btn btn-warning']"));
		ConfirmationAlertButton.click();
		driver.switchTo().alert().dismiss();//to cancel   or accept
		//prompt alert
		WebElement PromptAlert=driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
		PromptAlert.click();
		driver.switchTo().alert().sendKeys("Shamla");
		driver.switchTo().alert().accept();
		
	}

	public static void main(String[] args) {
		AlertPrograms ap=new AlertPrograms();
		ap.initializeBrowser();
		ap.alertSamples();
		ap.browserQuit();
		

	}

}
