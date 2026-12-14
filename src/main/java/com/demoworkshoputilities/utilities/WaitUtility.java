
package com.demoworkshoputilities.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public WaitUtility(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    public void applyImplicitWait() {

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));
    }
    // Wait for visibility
    public WebElement waitForVisibility(By locator) {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Wait for clickability
    public WebElement waitForClickable(By locator) {

        return wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Wait for presence
    public WebElement waitForPresence(By locator) {

        return wait.until(
            ExpectedConditions.presenceOfElementLocated(locator)
        );
    }

    // Wait for invisibility
    public boolean waitForInvisibility(By locator) {

        return wait.until(
            ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    // Wait for title
    public boolean waitForTitle(String title) {

        return wait.until(
            ExpectedConditions.titleContains(title)
        );
    }

    // Wait for alert
    public void waitForAlert() {

        wait.until(
            ExpectedConditions.alertIsPresent()
        );
    }
}
