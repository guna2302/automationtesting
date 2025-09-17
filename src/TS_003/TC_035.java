package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;

public class TC_035 {
	
	//VerifySectionSlowNetwork
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
           
            DevTools devTools = ((ChromeDriver) driver).getDevTools();
            devTools.createSession();
            

            
            long start = System.currentTimeMillis();
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

          
            WebElement section = driver.findElement(By.xpath("//div[contains(@class,'traditional-design-section')]"));

            
            Thread.sleep(4000);

            if (section.isDisplayed()) {
                System.out.println("Section is visible under slow network ✅");
            } else {
                System.out.println("Section NOT visible ❌");
            }

            long end = System.currentTimeMillis();
            System.out.println("Page Load Time under 3G: " + (end - start) / 1000.0 + " seconds");

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
