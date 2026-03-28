package tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String fileName) {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        try {
            File dest = new File("screenshots/" + fileName + ".png");
            FileUtils.copyFile(src, dest);
            System.out.println("Screenshot saved: " + fileName);
        } catch (IOException e) {
            System.out.println("Screenshot failed");
            e.printStackTrace();
        }
    }
}