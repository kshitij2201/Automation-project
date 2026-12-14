package com.demowebshop.utilities;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {
	
	WebDriver driver;
	
	public WebDriverUtility(WebDriver driver) {
        this.driver = driver;
    }

    // Maximize the browser
    public void maximizeTheBrowser() {
        driver.manage().window().maximize();
    }

    // Terminate the browser
    public void quitBrowser() {
        driver.quit();
    }
    
 // Open application
    public void openApplication(String url) {
        driver.get(url);
    }
    
    // Fetch title
    public String getTitle() {
        return driver.getTitle();
    }
    
    // Fetch URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    // Fetch current window handle
    public String getWindowHandle() {
        return driver.getWindowHandle();
    }
    
    // Fetch all window handles
    public Set<String> getWindowHandles() {
        return driver.getWindowHandles();
    }
   
    // Navigate to new application
    public void navigateToApplication(String url) {
        driver.navigate().to(url);
    }
    
    // Refresh the page
    public void refreshPage() {
        driver.navigate().refresh();
    }
    
    // Handle the new window
    public void switchToNewTab(String pageTitle) {

        for (String winId : driver.getWindowHandles()) {

            driver.switchTo().window(winId);

            if (driver.getTitle().contains(pageTitle)) {
                break;
            }
        }
    }
}
