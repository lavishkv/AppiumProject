import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileBrowserTest2 extends BrowserBaseTest{

    @Test
    public void TestingMobileBrowser(){

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");
        driver.findElement(By.xpath("//span[@class='navbar-toggler-icon']")).click();
        driver.findElement(By.cssSelector(".nav-link[routerlink='/products']")).click();
        ((JavascriptExecutor)driver).executeScript("window.scrollBy(0,1000)","");
        String text = driver.findElement(By.xpath("//a[normalize-space()='Devops']")).getText();
        Assert.assertEquals(text,"Devops");
        
    }
}
