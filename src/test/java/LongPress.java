import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LongPress extends BaseTest {

    @Test
    public void LongPressGesture() {
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Expandable Lists\"]")).click();
        driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
        WebElement longPress = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"People Names\"]"));
        LongPressAction(longPress);
        boolean longPressMenu = driver.findElement(By.id("android:id/title")).isDisplayed();
        Assert.assertTrue(longPressMenu, "LongPressMenu Appears");
        String longPressMenuText = driver.findElement(By.id("android:id/title")).getText();
        Assert.assertEquals(longPressMenuText, "Sample menu");
    }
}
