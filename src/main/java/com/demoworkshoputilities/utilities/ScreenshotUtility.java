
package com.demoworkshoputilities.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

    private WebDriver driver;

    public ScreenshotUtility(WebDriver driver) {
        this.driver = driver;
    }

    public String captureScreenshot(String screenshotName)
            throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File src = ts.getScreenshotAs(OutputType.FILE);

        File folder = new File("./failure_screenshots");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File trg = new File(folder, screenshotName + ".png");

        FileUtils.copyFile(src, trg);

        return trg.getAbsolutePath();
    }
}
