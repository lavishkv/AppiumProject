import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Locators extends BaseTest {

    @Test
    public void SetWifiName() {

        //AutomationCode
        //Locator = id,xpath,classname - you can use By.xyz AccessibilityId,AndroidUIAutomator - you can use AppiumBy.xyz
        driver.findElement(AppiumBy.accessibilityId("Preference")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"3. Preference dependencies\"]")).click();
        driver.findElement(By.id("android:id/checkbox")).click();
        driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
        String alertTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
        Assert.assertEquals(alertTitle, "WiFi settings");
        driver.findElement(By.id("android:id/edit")).sendKeys("Wifi101");
        driver.findElements(By.className("android.widget.Button")).get(1).click();

    }
}
