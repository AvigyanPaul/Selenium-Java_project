package com.Automation.Pages;

import com.Automation.ObjectRepository.loginObjectRepo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private loginObjectRepo loginOR;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.loginOR = new loginObjectRepo(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsernameAndPassword(String username, String password) {
        wait.until(ExpectedConditions.visibilityOf(loginOR.username));
        loginOR.username.sendKeys(username);
        loginOR.password.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginOR.loginBtn));
        loginOR.loginBtn.click();
        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    public boolean isDashboardDisplayed() {
        return driver.getCurrentUrl().contains("/dashboard");
    }
}
