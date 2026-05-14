package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionExamples extends Base{
	public void mouseEvents() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement firstElement=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		WebElement secondElement=driver.findElement(By.xpath("//div[@id='mydropzone']"));
		//locate the elements.now we have to take actions, to mouseover the mouse to first element
		//so first create obj of action class
		Actions action=new Actions(driver);//pass driver  
		action.moveToElement(firstElement).build().perform();//to perform action .build , .perform
		//to rightclick first element
		action.contextClick(firstElement).perform();
		//to double click the first element
		action.doubleClick(firstElement).perform();
		//to drag first element and drop in second
		action.dragAndDrop(firstElement, secondElement).perform();
		
		
		
	}

	public static void main(String[] args) {
	
//create class obj and call
		ActionExamples actionexamples=new ActionExamples();
		actionexamples.initializeBrowser();
		actionexamples.mouseEvents();
		//actionexamples.browserQuit();
	}

}
