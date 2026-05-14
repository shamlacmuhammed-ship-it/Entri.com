package seleniumprograms;

import java.io.File;
import java.io.IOException;
import java.awt.Desktop;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;

public class ScreenshotAutoOpen {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // Take screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Create folder if not exists
        File folder = new File("./screenshots");
        if (!folder.exists()) {
            folder.mkdir();
        }

        // Define destination file
        File dest = new File("./screenshots/homepage.png");

        // Copy screenshot to destination
        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot saved at: " + dest.getAbsolutePath());

        // 🔥 Automatically open the screenshot
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().open(dest);
        }

        driver.quit();
    }
}