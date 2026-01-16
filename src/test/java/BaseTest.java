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

public class BaseTest {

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

        //for emulator
        options.setDeviceName("AppiumTestingPhone");
        //for real device
        //options.setDeviceName("Android Device");

        //options.setApp("C:\\Users\\lavis\\IdeaProjects\\AppiumProject\\src\\test\\resources\\ApiDemos-debug.apk");
        options.setApp("C:\\Users\\lavis\\IdeaProjects\\AppiumProject\\src\\test\\resources\\General-Store.apk");
        options.setCapability("chromedriver_autodownload", true);

        //Setting up the android driver that our appium server is running on that URL and port with the options cabability
        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public void LongPressAction(WebElement ele) {
        driver.executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "duration", 2000));
    }

    public void ScrollIntoViewWhenItIsKnown(String ele) {
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + ele + "\"));"));
    }

    public void ScrollIntoViewWhenItIsUnknown() {
        boolean canScrollMore;
        do {
            canScrollMore = (Boolean) driver.executeScript("mobile: scrollGesture", Map.of("left", 100, "top", 100, "width", 800, "height", 1200, "direction", "down", "percent", 0.85));
        } while (canScrollMore);
    }

    public void SwipeAction(WebElement ele, String direction) {
        driver.executeScript("mobile: swipeGesture", ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId() , "direction", direction, "percent", 0.75));
    }

    public void DragAndDropGesture(WebElement ele, int x, int y){
        driver.executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) ele).getId(),
                "endX", x,
                "endY", y
        ));
    }

    public double GetFormattedAmount(String amount, int index){
        double Amount = Double.parseDouble(amount.substring(index));
        return Amount;
    }

    @AfterClass
    public void AppiumServerAndroidDriverStopConfig() {
        driver.quit();
        serverbuild.stop();
    }

}
