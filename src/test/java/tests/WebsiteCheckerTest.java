package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class WebsiteCheckerTest {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        extent = ExtentManager.getReport();
    }

    // 🔥 MAIN TEST (CHANGE URL HERE)
    @Test
    public void checkWebsite() throws Exception {

        String url = "https://www.wikipedia.org";  // 👉 change any website here

        test = extent.createTest("Website Check: " + url);

        driver.get(url);

        Thread.sleep(4000);

        String title = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();

        System.out.println("Title: " + title);
        System.out.println("URL: " + currentUrl);

        try {

            // ✅ Check 1: Title should not be empty
            Assert.assertTrue(title.length() > 0);

            // ✅ Check 2: URL should start with https
            Assert.assertTrue(currentUrl.startsWith("https"));

            System.out.println("Website is VALID");
            test.pass("Website Loaded Successfully");
            test.pass("Title: " + title);

        } catch (AssertionError e) {

            System.out.println("Website is INVALID");

            String path = ScreenshotUtil.captureScreenshot(driver, "WebsiteTest");

            test.fail("Website Failed")
                    .addScreenCaptureFromPath(path);

            throw e;
        }
    }

    @AfterTest
    public void tearDown() {

        extent.flush();
        driver.quit();
    }
}
