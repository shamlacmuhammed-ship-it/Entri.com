package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownExamples extends Base{
	public void selectclassExamples() {
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement selectdropdown=driver.findElement(By.xpath("//select[@id='single-input-field']"));
		//to create obj of selectclass
		Select se=new Select(selectdropdown);
		//select red by value
		se.selectByValue("Red");
		se.selectByVisibleText("Yellow");//yellow
		se.selectByIndex(3);//to select green
	}

	public static void main(String[] args) {
		DropDownExamples de=new DropDownExamples();
		de.initializeBrowser();
		de.selectclassExamples();
		//de.browserQuit();

	}

}
