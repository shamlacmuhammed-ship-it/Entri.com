package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locators extends Base{
	
	public void locatorsExample() {
	
	
	WebElement idAttribute=driver.findElement(By.id("button-one"));
	WebElement nameAttribute=driver.findElement(By.name("description"));
	WebElement linktestAttribute=driver.findElement(By.linkText("Radio Buttons Demo"));
	WebElement partiallinktestAttribute=driver.findElement(By.partialLinkText("Buttons Demo"));
	WebElement classNameAttribute=driver.findElement(By.className("card-header"));
	WebElement tagnameAttribute=driver.findElement(By.tagName("button"));
	WebElement cssSelector=driver.findElement(By.cssSelector("button#button-one"));//tag name with id # uses
	WebElement cssSelector2=driver.findElement(By.className("button.btn btn-primary"));//tag name with class uses .
	WebElement cssSelector3=driver.findElement(By.cssSelector("button[id='button-one']"));//tagname with [attribute=value]
	}
  public void xpathLocators(){
	  WebElement xpath=driver.findElement(By.xpath("//input[@id='single-input-field']"));//using simple xpath
	  WebElement contains=driver.findElement(By.xpath("//button[contains(@class,'btn btn')]"));//xpath using contains
	  WebElement startswithmethod=driver.findElement(By.xpath("//input[starts with(@class,form-control')]"));
	  WebElement textofmethod=driver.findElement(By.xpath("//button[text()='Show Message']"));
	  
  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
