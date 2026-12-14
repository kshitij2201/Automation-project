package com.practice;

import java.io.IOException;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.demowebshop.object__repository.RegisterPage;
import com.demowebshop.object__repository.RegisterResultPage;
import com.demowebshop.object__repository.WelcomePage;
import com.demowebshop.utilities.WebDriverUtility;
import com.demoworkshoputilities.utilities.ExcelUtility;
import com.demoworkshoputilities.utilities.FileUtility;
import com.demoworkshoputilities.utilities.JavaUtility;
import com.demoworkshoputilities.utilities.ScreenshotUtility;
import com.demoworkshoputilities.utilities.WaitUtility;

public class RegisterTest {
    static WebDriver driver = null;
	public static void main(String[] args) throws IOException {
		
    //create the utility object of file utility 
	FileUtility fu = new FileUtility();
	ExcelUtility eu = new ExcelUtility();
	
	String Gender = eu.readExcelFile("Register", 1, 0);
	String FirstName = eu.readExcelFile("Register", 1, 1);
	String LastName = eu.readExcelFile("Register", 1, 2);
	String EmailA = eu.readExcelFile("Register", 1, 3);
	String EmailB = eu.readExcelFile("Register", 1, 4);
	String Password = eu.readExcelFile("Register", 1, 5);
	String ValidEmail = EmailA+System.currentTimeMillis()+EmailB;
	
	
	String browser = fu.readPropertyValue("browser");
	String applicationUrl= fu.readPropertyValue("applicationUrl");
    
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
    
    //create the utility object of webdriver utility
  	WebDriverUtility utility = new WebDriverUtility(driver);
  	
    // Create WaitUtility object
  	WaitUtility wu = new WaitUtility(driver);
  	
  	 // Create WaitUtility object
  	JavaUtility ju = new JavaUtility();
  	
  	 // Create takescreenshootUtility object
  	ScreenshotUtility su = new ScreenshotUtility(driver);
  	
  	WelcomePage wp = new WelcomePage(driver);
  	RegisterPage rp = new RegisterPage(driver);
  	RegisterResultPage rrp = new RegisterResultPage(driver);
  			
    // Maximize browser reusable method from utility class
    utility.maximizeTheBrowser();
    
    // Apply implicit wait
	wu.applyImplicitWait();
	
    // Open application
    utility.openApplication(applicationUrl);
    // Refresh the page 
    utility.refreshPage();

    // Click on Register link
    wp.clickOnRegisterLink();
    
    // Fill and submit registration form
    rp.registerAsNewUser(Gender, FirstName, LastName, ValidEmail, Password);
    
       
    // Click Register button
    rp.clickOnRegisterButton();

    try {
    	  // Verify Registration    
        if (rrp.verifyRegistrationSuccessful()) {

            System.out.println("Registration Successful!");
         // Write generated email into Excel
           eu.writeExcelFile("Register", 1, 6, ValidEmail);
        } else {
            System.out.println("Registration Failed!"); 
            // Capture screenshot
            su.captureScreenshot(
                "LoginFailed_" + ju.getTimeStamp()
            );
            }
		
	} catch (NoSuchElementException e) {
		   System.out.println("Registration failed: " + e.getMessage());
		   // Capture screenshot
		   su.captureScreenshot(
				    "RegistrationFailed_" + ju.getTimeStamp()
				);
	}
    
    
    String url = utility.getCurrentUrl();
    String title = utility.getTitle();
    String parentWindow = utility.getWindowHandle();
   
    System.out.println(url);
    System.out.println(title);
    System.out.println(parentWindow);
    
    // quit the browser
    utility.quitBrowser();
	}

}
