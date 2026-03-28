package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By searchBox = By.name("q"); // example
    By loginBtn = By.id("login");

    // Actions
    public void openWebsite(String url) {
        driver.get(url);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isLoginButtonDisplayed() {
        return driver.findElement(loginBtn).isDisplayed();
    }
}