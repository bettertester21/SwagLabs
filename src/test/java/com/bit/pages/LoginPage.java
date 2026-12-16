package com.bit.pages;

import com.bit.base.BasePage;
import com.bit.utilities.SeleniumUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static com.bit.base.BaseTest.log;

public class LoginPage extends BasePage {

    SeleniumUtils selenium;
    public LoginPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

private final By usernameTXT = By.xpath("//*[@id='user-name']");
    private final By passwordTXT = By.xpath("//*[@id='password']");
    private final By loginBTN = By.xpath("//*[@id='login-button']");


    public void login(String user, String pwd) {
        log.debug("In start of Login Page");      //For debugging
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameTXT));
        selenium.enterText(usernameTXT, user);
        selenium.enterText(passwordTXT, pwd);
        selenium.click(loginBTN);
        
        log.debug("In end of Login Page");       //For debugging
    }
}
