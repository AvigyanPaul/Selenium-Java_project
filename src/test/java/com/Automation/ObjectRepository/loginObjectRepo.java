package com.Automation.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class loginObjectRepo {

    public WebDriver driver;

    public loginObjectRepo(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(how = How.XPATH,using = "//*[@name='username']")
    public WebElement username;

    @FindBy(how = How.XPATH, using = "//*[@name='password']")
    public WebElement password;

    @FindBy(how = How.XPATH, using = "//button[@type='submit']")
    public WebElement loginBtn;


}
