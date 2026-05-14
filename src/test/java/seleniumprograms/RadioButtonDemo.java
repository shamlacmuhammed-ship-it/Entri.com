package seleniumprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonDemo {

    WebDriver driver;

    // Method to launch browser
    public void setup() {
        driver = new ChromeDriver();
        driver.get("http://selenium.qabible.in/simple-form-demo.php");
        driver.manage().window().maximize();
    }

    // Method to perform actions
    public void selectRadioButton() {
        driver.findElement(By.linkText("Radio Buttons Demo")).click();
        driver.findElement(By.xpath("//input[@value='Female']")).click();
        driver.findElement(By.id("button-one")).click();

        String result = driver.findElement(By.id("message-one")).getText();
        System.out.println("Result: " + result);
    }

    // Method to close browser
    public void close() {
        driver.quit();
    }

    public static void main(String[] args) {

        // Object creation
        RadioButtonDemo obj = new RadioButtonDemo();

        obj.setup();
        obj.selectRadioButton();
        obj.close();
    }
} 