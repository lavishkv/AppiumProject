import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class EcommerceApp5 extends BaseTest{
    @Test
    public void CartProductAmountSum() throws InterruptedException {
        Thread.sleep(3000);
        driver.findElement(By.id("android:id/text1")).click();
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Argentina\"));"));
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Argentina']")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Palak");
        driver.findElement(AppiumBy.xpath("//android.widget.RadioButton[@text='Female']")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
        Thread.sleep(3000);

        driver.findElements(AppiumBy.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
        driver.findElements(AppiumBy.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();

        driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
        Thread.sleep(3000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.attributeToBe(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));

        List<WebElement> productPrice = driver.findElements(By.id("com.androidsample.generalstore:id/productPrice"));
        int productAvailableInCart = productPrice.size();
        System.out.println("productAvailableInCart: " + productAvailableInCart);

        double totalSum = 0;

        for (int i=0;i<productAvailableInCart;i++){
            String cartProductPrice = productPrice.get(i).getText();
            double actualPrice = Double.parseDouble(cartProductPrice.substring(1));
            System.out.println("produActualPrice: " + actualPrice);
            totalSum = totalSum + actualPrice;
            System.out.println("totalSumWithinLoop: " + totalSum);
        }

        System.out.println("totalSumOutsideLoop: " + totalSum);

        String totalProductAmount = driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
        double totalProductCartAmount = Double.parseDouble(totalProductAmount.substring(2));
        System.out.println("totalProductCartAmount: " + totalProductCartAmount);

        Assert.assertEquals(totalSum, totalProductCartAmount);
    }
}
