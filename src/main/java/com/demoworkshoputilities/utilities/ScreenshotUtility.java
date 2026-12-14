
package com.demoworkshoputilities.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

    private WebDriver driver;

    // Constructor
    public ScreenshotUtility(WebDriver driver) {
        this.driver = driver;
    }


public void captureScreenshot(String screenshotName)
        throws IOException {

    TakesScreenshot ts = (TakesScreenshot) driver;

    File src = ts.getScreenshotAs(OutputType.FILE);

    File folder = new File("./failure_screenshots");

    // Create folder if it does not exist
    if (!folder.exists()) {
        folder.mkdirs();
    }

    File trg = new File(
        folder, screenshotName + ".png"
    );

    // Copy screenshot
    FileUtils.copyFile(src, trg);
}

}
