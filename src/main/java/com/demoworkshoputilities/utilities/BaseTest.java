package com.demoworkshoputilities.utilities;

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
import org.testng.annotations.Parameters;

public class BaseTest {
	
	 protected WebDriver driver;
	 public WebDriverUtility wdu;
	 public static WaitUtility wu;
	 protected String Validemail;
	 protected String Validpassword;

@BeforeSuite
public void configureBeforeSuite(){
	System.out.println("initilize before suite");
}
@BeforeTest
public void configureBeforeTest() {
	System.out.println("initilize before test");
}
@BeforeClass
public void configureBeforeClass() {
	System.out.println("initilize before class");
}
@Parameters("browser")
@BeforeMethod(alwaysRun = true)
public void configureBeforeMethod(String browser) throws Exception {
	//create file utility
   FileUtility fu = new FileUtility();
   System.out.println(driver);
   String applicationUrl = fu.readPropertyValue("applicationUrl");

   Validemail = fu.readPropertyValue("email");
   Validpassword = fu.readPropertyValue("password");

   if (browser.equalsIgnoreCase("chrome")) {
       driver = new ChromeDriver();
   } else if (browser.equalsIgnoreCase("edge")) {
       driver = new EdgeDriver();
   } else if (browser.equalsIgnoreCase("firefox")) {
       driver = new FirefoxDriver();
   } else {
       throw new IllegalArgumentException("Invalid browser: " + browser);
   }

   wdu = new WebDriverUtility(driver);
   wu = new WaitUtility(driver);

   wdu.maximizeTheBrowser();
   wu.applyImplicitWait();
   wdu.openApplication(applicationUrl);
   wdu.refreshPage();

}
@AfterMethod(alwaysRun = true)
public void configureAfterMethod() {
	System.out.println("terminate after Method");
	
	// Close browser
	wdu.quitBrowser();
}
@AfterClass
public void configureAfterClass() {
	System.out.println("terminate after class");
}
@AfterTest
public void configureAfterTest() {
	System.out.println("terminate after Test");
}
@AfterSuite
public void configureAfterSuite() {
	System.out.println("terminate after suite");
}
}
