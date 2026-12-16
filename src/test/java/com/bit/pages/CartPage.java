package com.bit.pages;

import com.bit.base.BasePage;
import com.bit.utilities.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    SeleniumUtils selenium;
    public CartPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

    private By checkout = By.id("checkout");

    public void clickOnCheckout()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkout));
        selenium.click(checkout);
    }
}
