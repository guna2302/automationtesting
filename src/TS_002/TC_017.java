package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_017 {
	
	//VerifyCarouselDisplayed
	
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

           
            Thread.sleep(2000);

           
            WebElement carousel = driver.findElement(By.xpath("//div[contains(@class,'carousel')]"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", carousel);
            Thread.sleep(1000);

            
            if (carousel.isDisplayed()) {
                System.out.println("TEST PASSED: Carousel displayed correctly without layout issues.");
            } else {
                System.out.println("TEST FAILED: Carousel not visible on page load.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
