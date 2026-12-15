package com.bit.utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumUtils {

    private WebDriver driver;
    private WebDriverWait wait;

    public SeleniumUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Check whether element is displayed
    public boolean isDisplayed(By locator) {
        try {
            WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
            );
            return element.isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    // Check whether element is enabled
    public boolean isEnabled(By locator) {
        try {
            WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
            );
            return element.isEnabled();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    // Check whether element is clickable
    public boolean isActionable(By locator) {
        try {
            wait.until(
                ExpectedConditions.elementToBeClickable(locator)
            );
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    // Click action
    public void click(By locator) {
        try {
            WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
            );

            if (element.isDisplayed() && element.isEnabled()) {
                element.click();
            } else {
                throw new RuntimeException(
                    "Element is not displayed or enabled: " + locator
                );
            }

        } catch (TimeoutException e) {
            throw new RuntimeException(
                "Element is not clickable: " + locator, e
            );
        }
    }

    // Enter text
    public void enterText(By locator, String text) {
        try {
            WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
            );

            if (!element.isEnabled()) {
                throw new RuntimeException(
                    "Element is disabled: " + locator
                );
            }

            element.clear();
            element.sendKeys(text);

        } catch (TimeoutException e) {
            throw new RuntimeException(
                "Element is not visible: " + locator, e
            );
        }
    }

    // Clear text
    public void clear(By locator) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        if (element.isEnabled()) {
            element.clear();
        } else {
            throw new RuntimeException(
                "Element is disabled: " + locator
            );
        }
    }

    // Get text
    public String getText(By locator) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        return element.getText();
    }

    // Get attribute value
    public String getAttribute(By locator, String attribute) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        return element.getAttribute(attribute);
    }

    // Check whether element exists
    public boolean isPresent(By locator) {
        try {
            wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
            );
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
