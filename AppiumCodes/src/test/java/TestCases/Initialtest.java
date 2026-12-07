package TestCases;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.BaseOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.Capabilities;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class Initialtest {

    @Test
    public void tester() throws MalformedURLException {

        Capabilities capabilities=new BaseOptions<>().amend("platformName", "Android")
                .amend("appium:automationName", "UiAutomator2")
                .amend("appium:deviceName", "Small_Phone")
                .amend("appium:platformVersion", "8.1")
                .amend("appium:avd", "Small_Phone")
                .amend("appium:appWaitActivity", "*")
                .amend("appium:app", "C:\\Users\\vinay\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk")
                .amend("appium:ensureWebviewsHavePages", true)
                .amend("appium:nativeWebScreenshot", true)
                .amend("appium:newCommandTimeout", 3600)
                .amend("appium:connectHardwareKeyboard", true);

        AppiumDriver driver=new AndroidDriver(new URL("http://localhost:4723/wd/hub"),capabilities);
        driver.findElement(By.xpath("//android.widget.EditText[@content-desc='test-Username']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//android.widget.EditText[@content-desc='test-Password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc='test-LOGIN']")).click();
    }
}
