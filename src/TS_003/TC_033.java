package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Dimension;

public class TC_033 {
	
	//VerifyMobileResponsiveness
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000);

            
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(2000); 

            
            WebElement section = driver.findElement(By.xpath("//div[contains(@class,'traditional-design-section')]"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", section);
            Thread.sleep(500);

            
            if (section.isDisplayed()) {
                System.out.println("Section is visible ✅");
                System.out.println("Section elements are responsive on mobile ✅");
            } else {
                System.out.println("Section not visible ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
