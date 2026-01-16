import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

public class MobileBrowserTest extends BrowserBaseTest{

    @Test
    public void TestingMobileBrowser(){
        driver.get("https://www.google.com/");
        System.out.println("Page Title: " + driver.getTitle());
        driver.findElement(By.name("q")).sendKeys("Test Results");
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
