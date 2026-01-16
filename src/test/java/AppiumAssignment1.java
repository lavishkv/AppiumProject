import io.appium.java_client.AppiumBy;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppiumAssignment1 extends BaseTest {
    @Test
    public void Assignment() {
        driver.findElement(AppiumBy.accessibilityId("App")).click();
        driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
        String screenHeader = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"App/Alert Dialogs\"]")).getText();
        Assert.assertEquals(screenHeader, "App/Alert Dialogs");
        driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();
        String ButtonText = driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]")).getText();
        System.out.println(ButtonText);
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button2\"]")).click();
        driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with ultra long message")).click();
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button3\"]")).click();
        driver.findElement(AppiumBy.accessibilityId("Text Entry dialog")).click();
        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/username_edit\"]")).sendKeys("Test");
        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/password_edit\"]")).sendKeys("Test@123");
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]")).click();





    }
}
