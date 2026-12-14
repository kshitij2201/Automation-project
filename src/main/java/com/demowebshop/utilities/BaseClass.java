	package com.demowebshop.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	
	 public static WebDriver driver;
	 public static String browserName;
	 public static String url;
	 public static String validEmail;
	 public static String validPassword;
	 public static WebDriverUtility wdu;

	@BeforeSuite
	public void configBeforeSuite() {
	System.out.println("initilizing before suite");	
	}
	
	@BeforeTest
	public void configBeforeTest(){
	System.out.println("initilizing beofre test ");	
	}
	
	@BeforeClass(alwaysRun = true)
	public void configBeforeClass() throws FileNotFoundException, IOException {
	System.out.println("initilizing before Class ");	
	FileUtility fu = new FileUtility();

    url = fu.readKeyValue("applicationUrl");
    validEmail = fu.readKeyValue("email");
    validPassword = fu.readKeyValue("password");
    browserName = fu.readKeyValue("browser");
	}
	
	@BeforeMethod(alwaysRun = true)
	public void configBeforeMethod() {
	System.out.println("initilizing before method");	
	 if (browserName.contains("chrome")) {
         driver = new ChromeDriver();
     } else if (browserName.contains("edge")) {
         driver = new EdgeDriver();
     } else if (browserName.contains("firefox")) {
         driver = new FirefoxDriver();
     } else {
         throw new IllegalArgumentException("Invalid browser name: " + browserName);
     }
	 
     wdu = new WebDriverUtility(driver);
     // maximize the browser 
     wdu.maximizeTheBrowser();
     
     // Apply Implicit Wait
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     
     // Open Application
     wdu.openApplication(url);

	}
	
	@AfterMethod(alwaysRun = true)
	public void configAfterMethod() {
		System.out.println("Termanating after  method");
		wdu.quitBrowser();
	}
	
	@AfterClass(alwaysRun = true)
	public void configAfterClass() {
		System.out.println("Termanating after  class");
	}
	@AfterTest
	public void configAfterTest() {
		System.out.println("Termanating after test ");
	}
	@AfterSuite
	public void configAfterSuite() {
		System.out.println("Termanating after suite");
	}

}
