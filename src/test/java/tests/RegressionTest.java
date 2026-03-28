package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;

import utils.ScreenshotUtil;
import utils.ExtentManager;

public class RegressionTest {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    // Setup
    @BeforeTest
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        extent = ExtentManager.getReport();
    }

    // ================= AMAZON TEST =================
    @Test
    public void testAmazon() throws Exception {

        test = extent.createTest("Amazon Test");

        driver.get("https://www.amazon.in");

        Thread.sleep(5000);

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        try {

            Assert.assertTrue(title.contains("Amazon"));
            System.out.println("Test Passed");

            test.pass("Amazon Test Passed");

        } catch (AssertionError e) {

            System.out.println("Test Failed");

            String path = ScreenshotUtil.captureScreenshot(driver, "AmazonTest");

            test.fail("Amazon Test Failed")
                    .addScreenCaptureFromPath(path);

            throw e;
        }
    }

    // ================= GOOGLE TEST =================
    @Test
    public void testGoogle() throws Exception {

        test = extent.createTest("Google Test");

        driver.get("https://www.google.com");

        Thread.sleep(5000);

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        try {

            Assert.assertTrue(title.contains("Google"));
            System.out.println("Test Passed");

            test.pass("Google Test Passed");

        } catch (AssertionError e) {

            System.out.println("Test Failed");

            String path = ScreenshotUtil.captureScreenshot(driver, "GoogleTest");

            test.fail("Google Test Failed")
                    .addScreenCaptureFromPath(path);

            throw e;
        }
    }

    // Tear down
    @AfterTest
    public void tearDown() {

        extent.flush(); // generate report
        driver.quit();
    }
}