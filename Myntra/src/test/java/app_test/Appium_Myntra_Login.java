package app_test;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.util.Assert;

import io.appium.java_client.android.AndroidDriver;
public class Appium_Myntra_Login {

    AndroidDriver driver;
    ExtentReports extent;
    ExtentTest test1;

    @BeforeTest
    public void setup() throws MalformedURLException {
        extent = ExtentManager.getInstance();  // ✅ Correct method name (capital I)

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("deviceName", "realme C11"); // exact device name or model
        caps.setCapability("udid", "EYSWBYFQHEUWKZ6P"); // match adb devices output
        caps.setCapability("platformVersion", "15");
        caps.setCapability("appPackage", "com.myntra.android");
        caps.setCapability("appActivity", "com.myntra.android.SplashActivity");
        caps.setCapability("noReset", true);


        URL url = new URL("http://127.0.0.1:4723/wd/hub");
        driver = new AndroidDriver(url, caps);
        System.out.println("✅ Myntra app launched successfully!");
    }

    @Test(priority = 1)
    public void openMyntraBagTest() throws InterruptedException {
        test1 = extent.createTest("Myntra App - Open Bag Test");
        test1.log(Status.INFO, "Starting Myntra Bag functionality test...");

        Thread.sleep(10000);

        try {
            // Wait for the UI to load properly
            Thread.sleep(3000);

            // Locate the "Bag" icon on bottom navigation
            WebElement bagIcon = driver.findElement(By.xpath("//android.widget.TextView[@text='Bag']"));

            if (bagIcon.isDisplayed()) {
                System.out.println("✅ Bag icon is visible on the screen");
                test1.log(Status.PASS, "✅ Bag icon is visible on the screen");

                // Click on Bag icon
                bagIcon.click();
                test1.log(Status.INFO, "🛍️ Clicked on 'Bag' icon");
                System.out.println("🛍️ Clicked on 'Bag' icon");

                // Wait for navigation to complete
                Thread.sleep(4000);

                // Locate header on Bag screen
                WebElement bagHeader = driver.findElement(By.xpath("//android.widget.TextView[@text='MY BAG']"));

                if (bagHeader.isDisplayed()) {
                    test1.log(Status.PASS, "✅ Bag screen opened successfully!");
                    System.out.println("✅ Bag screen opened successfully!");
                } else {
                    test1.log(Status.FAIL, "❌ Bag screen did not open as expected!");
                    System.out.println("❌ Bag screen did not open as expected!");
                }
            } else {
                test1.log(Status.FAIL, "❌ Bag icon not found on screen!");
                System.out.println("❌ Bag icon not found on screen!");
            }

        } catch (Exception e) {
            test1.log(Status.FAIL, "❌ Error occurred while opening Bag: " + e.getMessage());
            System.out.println("❌ Exception: Could not open Bag - " + e.getMessage());
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Myntra app closed successfully!");
        }
        extent.flush();
    }
}
