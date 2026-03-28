package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class SecurityTest {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        extent = ExtentManager.getReport();

        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void websiteSecurityTest() {

        test = extent.createTest("Website Security Test");

        String url = driver.getCurrentUrl();
        String title = driver.getTitle();

        if (url.startsWith("https")) {
            test.pass("✅ Valid URL: " + url);
        } else {
            test.fail("❌ Invalid URL: " + url);
        }

        if (title.contains("Demo Web Shop")) {
            test.pass("✅ Valid Title: " + title);
        } else {
            test.fail("❌ Invalid Title: " + title);
        }

        if (url.startsWith("https") && title.contains("Demo Web Shop")) {
            test.pass("🔐 Website is SAFE");
        } else {
            test.fail("⚠ Website is NOT SAFE");
        }
    }

    @Test
    public void loginTest() throws Exception {

        test = extent.createTest("Login Security Test");

        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.id("Email")).sendKeys("' or 1=1 - -");
        driver.findElement(By.id("Password")).sendKeys("wrongpassword");

        driver.findElement(By.cssSelector("input.login-button")).click();

        String error = driver.findElement(By.className("message-error")).getText();

        if (error.contains("unsuccessful")) {
            test.pass("✅ Login Security Working");
        } else {
            test.fail("❌ Login Security Failed");
        }

        String path = ScreenshotUtil.captureScreenshot(driver, "LoginTest");

        test.addScreenCaptureFromPath(path);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        extent.flush(); // ⭐ VERY IMPORTANT
    }
}