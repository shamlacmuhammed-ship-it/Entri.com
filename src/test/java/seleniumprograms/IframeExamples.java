package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class IframeExamples extends Base {
	public void iframeSamples() {
		driver.navigate().to("https://demo.guru99.com/test/guru99home/");
		driver.switchTo().frame("a077aa5e");//switch to iframe
		WebElement iframeElement=driver.findElement(By.xpath("//img[@src=\"Jmeter720.png\"]"));
		iframeElement.click();
		driver.switchTo().defaultContent();//back from iframe to do remaining elements working
	}

	public static void main(String[] args) {
		IframeExamples ife=new IframeExamples();
		ife.initializeBrowser();
		ife.iframeSamples();
		ife.browserQuit();

	}

}
