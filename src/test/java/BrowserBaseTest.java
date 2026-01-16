import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class BrowserBaseTest {

    public AndroidDriver driver;
    public AppiumDriverLocalService serverbuild;

    @BeforeClass
    public void AppiumServerAndroidDriverStartConfig() {

        //Below server build lines is to eliminate starting server again and again manually through cmd before running any test.
        serverbuild = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\lavis\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withArgument(() -> "--allow-insecure", "chromedriver_autodownload")
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        serverbuild.start();


        //Defining capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("AppiumTestingPhone");
        options.setPlatformName("Android");
        options.withBrowserName("Chrome");

        //Setting up the android driver that our appium server is running on that URL and port with the options cabability
        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterClass
    public void AppiumServerAndroidDriverStopConfig() {
        driver.quit();
        serverbuild.stop();
    }

}
