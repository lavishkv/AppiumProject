import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppPackageActivity extends BaseTest {

        @Test
        public void AppiumActivities() throws InterruptedException {

            //adb shell dumpsys window displays | find "mCurrentFocus" -> Windows
//          Activity activity = new Activity("io.appium.android.apis", "io.appium.android.apis.preference.PreferenceDependencies");
//          driver.startActivity(activity);
            ((JavascriptExecutor)driver).executeScript("mobile: startActivity", ImmutableMap.of(
                    "intent","io.appium.android.apis/io.appium.android.apis.preference.PreferenceDependencies"));
            Thread.sleep(2000);
            driver.findElement(By.id("android:id/checkbox")).click();
            Thread.sleep(2000);

            //DeviceRotationToLandscape
            DeviceRotation landscape = new DeviceRotation(0, 0, 90);
            driver.rotate(landscape);

            Thread.sleep(2000);
            driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
            String alertTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
            Assert.assertEquals(alertTitle, "WiFi settings");

            //Copy & Paste From Clipboard
            driver.setClipboardText("8165Wifi");
            driver.findElement(By.id("android:id/edit")).sendKeys(driver.getClipboardText());

            driver.findElements(By.className("android.widget.Button")).get(1).click();

            //KeyEvent
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            driver.pressKey(new KeyEvent(AndroidKey.HOME));

        }
    }

