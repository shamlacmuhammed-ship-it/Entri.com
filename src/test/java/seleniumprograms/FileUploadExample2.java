package seleniumprograms;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUploadExample2 {
		
		public static void main(String args[]) throws AWTException {
			
			
			WebDriver driver=new ChromeDriver();
			driver.navigate().to("https://smallpdf.com/word-to-pdf");
			WebElement chooseFilesClick=driver.findElement(By.xpath("//span[text()='Choose Files']"));
			chooseFilesClick.click();
			StringSelection stringSelection = new StringSelection("C:\\Users\\ACER\\Documents\\1.pdf");
			   Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
			   
			   //action class use cheythu webelements ayittu interatact cheyunnu
			   //file upload polathe window dialog selenium direct handle cheyilla, so we use robot class
			 //keyboard mouseevents programatically avide control cheyekum
			   Robot robot = new Robot();
			   robot.delay(250);
			   robot.keyPress(KeyEvent.VK_ENTER);
			   robot.keyRelease(KeyEvent.VK_ENTER);
			   
			    robot.keyPress(KeyEvent.VK_CONTROL);
				robot.keyPress(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_CONTROL);
				robot.keyPress(KeyEvent.VK_ENTER);
				robot.delay(90);
				robot.keyRelease(KeyEvent.VK_ENTER);
				
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
				// Wait for file upload and Convert button
		        WebElement convertBtn = wait.until(
		                ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Convert']"))
		        );
		        convertBtn.click();
		        

		        // Wait for Download (Done) button
		        WebElement downloadBtn = wait.until(
		                ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Download')]"))
		        );
		        downloadBtn.click();

		        System.out.println("File uploaded and converted successfully!");

		      
		        driver.quit();

	}
	}

	

