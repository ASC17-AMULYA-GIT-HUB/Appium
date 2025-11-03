package com.myntra.reports;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshots {

    static String projectPath = System.getProperty("user.dir");

    public static String Capture(WebDriver driver, String testName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String dest = projectPath + "/src/test/resources/Screenshots/" + testName + ".png";
        File destFile = new File(dest);
        FileUtils.copyFile(src, destFile);
        return dest;
    }
}
