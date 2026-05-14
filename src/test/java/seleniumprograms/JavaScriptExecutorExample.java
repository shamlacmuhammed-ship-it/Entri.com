package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptExecutorExample extends Base {
	public void javaScript() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		JavascriptExecutor js = (JavascriptExecutor)driver;//syntax
		js.executeScript("window,scrollBy(0,350)", "");
		js.executeScript("window,scrollBy(0,-350)", "");
		WebElement entermessagetextfield=driver.findElement(By.xpath("//input[@id='single-input-field']"));
		entermessagetextfield.sendKeys("Hello");
		WebElement showmessagebutton=driver.findElement(By.xpath("//button[@id='button-one']"));
		js.executeScript("arguments[0].click();", showmessagebutton);
	}

	public static void main(String[] args) {
		JavaScriptExecutorExample jee=new JavaScriptExecutorExample();
		jee.initializeBrowser();
		jee.javaScript();
		jee.browserQuit();

	}

}
