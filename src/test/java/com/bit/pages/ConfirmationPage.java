package com.bit.pages;

import com.bit.base.BasePage;
import com.bit.utilities.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage extends BasePage {

//    public ConfirmationPage(WebDriver driver) {
//        super(driver);
//    }

    SeleniumUtils selenium;
    public ConfirmationPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

    private By finish = By.id("finish");

    public void clickOnFinish()
    {
//        if(driver.findElement(finish).isDisplayed())
//        driver.findElement(finish).click();
        selenium.click(finish);

    }
}
