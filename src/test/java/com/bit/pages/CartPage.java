package com.bit.pages;

import com.bit.base.BasePage;
import com.bit.utilities.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
//    public CartPage(WebDriver driver) {
//        super(driver);
//    }

    SeleniumUtils selenium;
    public CartPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

    private By checkout = By.id("checkout");

    public void clickOnCheckout()
    {
//        if(driver.findElement(checkout).isDisplayed())
//        driver.findElement(checkout).click();
        selenium.click(checkout);
    }
}
