package com.bit.pages;

import com.bit.base.BasePage;
import com.bit.utilities.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ConfirmationPage extends BasePage {

    SeleniumUtils selenium;
    public ConfirmationPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

    private By finish = By.id("finish");

    public void clickOnFinish()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(finish));
        selenium.click(finish);
    }
}
