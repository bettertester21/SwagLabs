package com.bit.pages;

import com.bit.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.bit.utilities.SeleniumUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {

    SeleniumUtils selenium;
    public ProductsPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

    private By backpack = By.id(("add-to-cart-sauce-labs-backpack"));
//    private By backpack = By.xpath(("//*[@id='add-to-cart-sauce-labs-backpack']"));
    private By shoppingCart = By.xpath("//*[@id=\"shopping_cart_container\"]");

   public void clickOnBackpackProduct()
   {
       wait.until(ExpectedConditions.visibilityOfElementLocated(backpack));
       selenium.click(backpack);
   }

    public void clickOnShoppingCart()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(shoppingCart));
        selenium.click(shoppingCart);
    }
    
}
