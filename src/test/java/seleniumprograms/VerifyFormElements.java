package seleniumprograms;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyFormElements {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.qabrains.com/registration");

        // Simple wait
        try { Thread.sleep(3000); } catch (Exception e) {}

        Map<String, Boolean> map = new HashMap<>();

        // Simple checks
        map.put("nameField", driver.findElements(By.xpath("//input[@type='text']")).size() > 0);

        map.put("Country", driver.findElements(By.tagName("select")).size() > 0);

        // Account Type (assume 2nd dropdown)
        map.put("AccountType", driver.findElements(By.tagName("select")).size() >= 2);

        map.put("EmailField", driver.findElements(By.xpath("//input[@type='email']")).size() > 0);

        map.put("PasswordField", driver.findElements(By.xpath("//input[@type='password']")).size() > 0);

        map.put("ConfirmPasswordField", driver.findElements(By.xpath("(//input[@type='password'])[2]")).size() > 0);

        map.put("SignUpBotton", driver.findElements(By.tagName("button")).size() > 0);

        System.out.println(map);

        driver.quit();
    }
}