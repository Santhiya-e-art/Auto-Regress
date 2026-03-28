package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class EcommerceTest {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        extent = ExtentManager.getReport();
    }

    // ================= LOGIN TEST =================
    @Test
    public void testLogin() throws Exception {

        test = extent.createTest("E-commerce Login Test");

        driver.get("https://www.saucedemo.com");

        Thread.sleep(3000);

        try {
            // Enter username
            driver.findElement(By.id("user-name")).sendKeys("standard_user");

            // Enter password
            driver.findElement(By.id("password")).sendKeys("secret_sauce");

            // Click login
            driver.findElement(By.id("login-button")).click();

            Thread.sleep(3000);

            // Validate login success (check URL)
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));

            System.out.println("Login Successful");
            test.pass("Login Test Passed");

        } catch (AssertionError e) {

            System.out.println("Login Failed");

            String path = ScreenshotUtil.captureScreenshot(driver, "LoginTest");

            test.fail("Login Test Failed")
                    .addScreenCaptureFromPath(path);

            throw e;
        }
    }

    // ================= ADD TO CART TEST =================
    @Test
    public void testAddToCart() throws Exception {

        test = extent.createTest("Add To Cart Test");

        driver.get("https://www.saucedemo.com");

        Thread.sleep(3000);

        try {
            // Login first
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            Thread.sleep(3000);

            // Add product to cart
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

            // Open cart
            driver.findElement(By.className("shopping_cart_link")).click();

            Thread.sleep(2000);

            // Validate cart page
            Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));

            System.out.println("Product Added to Cart");
            test.pass("Add to Cart Passed");

        } catch (AssertionError e) {

            System.out.println("Add to Cart Failed");

            String path = ScreenshotUtil.captureScreenshot(driver, "CartTest");

            test.fail("Cart Test Failed")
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