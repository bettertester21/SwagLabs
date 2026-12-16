package com.bit.pages;

import com.bit.base.BasePage;
import com.bit.utilities.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {

    SeleniumUtils selenium;
    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

    private By firstNameTxt =By.id("first-name");
    private By lastNameTxt =By.id("last-name");
    private By postalCodeTxt =By.id("postal-code");

    private By continueBtn =By.id("continue");

    public void checkOut(String firstName,String lastName,String postalCode)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameTxt));
        selenium.enterText(firstNameTxt,firstName);

        selenium.enterText(lastNameTxt,lastName);
        selenium.enterText(postalCodeTxt,postalCode);
        selenium.click(continueBtn);

    }

}
