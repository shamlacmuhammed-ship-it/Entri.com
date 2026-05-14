package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckBox extends Base {

    public void verifySingleCheckBoxDemo() {
    	driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
    	WebElement singleCheckBox=driver.findElement(By.xpath("//input[@id='gridCheck']"));
    	singleCheckBox.click();

        // Validate using boolean
        boolean isSelected = singleCheckBox.isSelected();

        if (isSelected) {
            System.out.println("✅ Checkbox is selected");
        } else {
            System.out.println(" Checkbox is NOT selected");
        }
        }
        public static void main(String args[]) {
        	CheckBox obj=new CheckBox();
        	obj.initializeBrowser();
        	obj.verifySingleCheckBoxDemo();
        	obj.browserQuit();
        }
        	
        	
}
        
    	
    