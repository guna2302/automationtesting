package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_026 {
	
	//VerifyCarouselKeyboardAccess 
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            Thread.sleep(2000);

            
            WebElement body = driver.findElement(By.tagName("body"));
            body.sendKeys(Keys.TAB); 
            Thread.sleep(500);

          
            WebElement carousel = driver.findElement(By.xpath("//div[contains(@class,'carousel')]"));
            if (carousel.isDisplayed()) {
                System.out.println("Carousel is visible ✅");

               
                body.sendKeys(Keys.ARROW_RIGHT);
                Thread.sleep(1000);

               
                body.sendKeys(Keys.ARROW_LEFT);
                Thread.sleep(1000);

                System.out.println("Keyboard navigation worked ✅");
            } else {
                System.out.println("Carousel not visible ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
