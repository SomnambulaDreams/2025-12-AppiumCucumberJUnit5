package home.javaqa.mi;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class Example {

    static AppiumDriver driver;

    static void main() throws MalformedURLException, URISyntaxException, InterruptedException {
        openMobileApp();
    }

    public static void openMobileApp() throws MalformedURLException, URISyntaxException, InterruptedException {
        DesiredCapabilities caps = getDesiredCapabilities();

        URL url = new URI("http://127.0.0.1:4723").toURL();
        driver = new AppiumDriver(url, caps);

        Thread.sleep(20000);

        driver.findElement(new By.ByXPath("//android.widget.Button[@resource-id=\"org.simple.clinic.staging:id/nextButton\"]")).click();

        String actualSearchHyperTension = driver.findElement(
                new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"org.simple.clinic.staging:id/introOneTextView\")")
        ).getText();
        assertEquals("Search & find \nthousands of patients \nwith hypertension", actualSearchHyperTension);

        String actualBloodPressure = driver.findElement(
                new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"org.simple.clinic.staging:id/introTwoTextView\")")
        ).getText();
        assertEquals("Maintain records of \nblood pressures \n& medicines", actualBloodPressure);

        String actualReminderMessage = driver.findElement(
                new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"org.simple.clinic.staging:id/introThreeTextView\")")
        ).getText();
        assertEquals("Patients receive\nreminder messages\nto return for visits", actualReminderMessage);


        Thread.sleep(2000);

        driver.findElement(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"org.simple.clinic.staging:id/getStartedButton\")")).click();

        String actualTermsUsage = driver.findElement(new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Terms of Use\")")).getText();
        assertEquals("Terms of Use", actualTermsUsage);

        driver.findElement(new AppiumBy.ByAndroidUIAutomator("new UiSelector().className(\"android.widget.Button\")")).click();
        Thread.sleep(3000);

        String actualIndiaCountry = driver.findElement(new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"India\")")).getText();
        assertEquals("India", actualIndiaCountry);

        driver.findElement(new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"India\")")).click();
        Thread.sleep(2000);

        driver.findElement(new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Goa\")")).click();
        Thread.sleep(2000);
    }

    private static DesiredCapabilities getDesiredCapabilities() {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("appium:autoGrantPermissions", true);
        caps.setCapability("appium:deviceName", "sdk_gphone64_x86_64");
        caps.setCapability("appium:udid", "emulator-5554");
        caps.setCapability("appium:platformName", "ANDROID");
        caps.setCapability("appium:platformVersion", "16");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:appPackage", "org.simple.clinic.staging");
        caps.setCapability("appium:appActivity", "org.simple.clinic.setup.SetupActivity");
        return caps;
    }
}
