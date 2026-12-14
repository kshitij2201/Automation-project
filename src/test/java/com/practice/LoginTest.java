package com.practice;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.demowebshop.object__repository.LoginPage;
import com.demowebshop.object__repository.LoginResultPage;
import com.demowebshop.object__repository.WelcomePage;
import com.demowebshop.utilities.WebDriverUtility;
import com.demoworkshoputilities.utilities.FileUtility;
import com.demoworkshoputilities.utilities.JavaUtility;
import com.demoworkshoputilities.utilities.ScreenshotUtility;
import com.demoworkshoputilities.utilities.WaitUtility;

public class LoginTest {
	 public static void main(String[] args) throws InterruptedException, FileNotFoundException, IOException {
		 	
		    //create the utility object of file utility 
			FileUtility fu = new FileUtility();
			
	        String browser =  fu.readPropertyValue("browser");
	        String applicationUrl =  fu.readPropertyValue("applicationUrl");
	        String Validemail =  fu.readPropertyValue("email");
	        String Validpassword =  fu.readPropertyValue("password");
	        
	        // Launch Chrome Browser
	        WebDriver driver ;
	        
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();

	        } else if (browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();

	        } else if (browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();

	        } else {
	            throw new IllegalArgumentException(
	                "Invalid browser: " + browser);
	        }
	        
	        WebDriverUtility wdu = new WebDriverUtility(driver);
	        WaitUtility wu = new WaitUtility(driver);
	        JavaUtility ju = new JavaUtility();
	        ScreenshotUtility su = new ScreenshotUtility(driver);
	        WelcomePage wp = new WelcomePage(driver);
	        LoginPage lp = new LoginPage(driver);
	        LoginResultPage lrp = new LoginResultPage(driver);
	        
	        
	        // Maximize Browser
	        wdu.maximizeTheBrowser();
	        
	        // Apply implicit wait
	    	wu.applyImplicitWait();

	        // Open Demo Web Shop Website
	        wdu.openApplication(applicationUrl);
	        
	        // Click on Login Link
	        wp.clickOnLoginLink();
	        
	        // Enter valid Email and valid password
	        lp.loginAsValidUser(Validemail, Validpassword);

	        // Click Remember Me Checkbox
	        lp.clickOnRememberMeCheckbox();

	        // Click Login Button
	        lp.clickOnLoginButton();

	        try {
	        	// Wait for successful login
	
	        	wu.waitForVisibility(By.linkText(Validemail));
	
	        	if (lrp.verifyLoginSuccessful()) {
	        		System.out.println("Login Successful!");
	        	}

	        } catch (TimeoutException e) {
	        	System.out.println("Login Failed!");
	        	// Capture screenshot
	        	su.captureScreenshot(
	        			"LoginFailed_" + ju.getTimeStamp()
	        			);
	        } finally {
	        	// Close browser
	        	wdu.quitBrowser();
	        }	 }
		}
