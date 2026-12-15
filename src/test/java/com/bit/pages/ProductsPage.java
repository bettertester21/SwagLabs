package com.bit.pages;

import com.bit.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.bit.utilities.SeleniumUtils;

public class ProductsPage extends BasePage {

    //WebDriver driver;
    SeleniumUtils selenium;
    public ProductsPage(WebDriver driver) {
        super(driver);
        this.selenium = new SeleniumUtils(driver);
    }

//    public ProductsPage(WebDriver driver) {
//        super(driver);
//        this.driver = driver;
//    }

//    private By backpack = By.id(("add-to-cart-sauce-labs-backpack"));
    private By backpack = By.xpath(("//*[@id='add-to-cart-sauce-labs-backpack']"));
    private By shoppingCart = By.xpath("//*[@id=\"shopping_cart_container\"]");

   public void clickOnBackpackProduct()
   {
//       if(driver.findElement(backpack).isDisplayed())
//       driver.findElement(backpack).click();
       selenium.click(backpack);

   }

    public void clickOnShoppingCart()
    {
//        if(driver.findElement(shoppingCart).isDisplayed())
//        driver.findElement(shoppingCart).click();
        selenium.click(shoppingCart);
    }

    
}
