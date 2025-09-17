package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;

public class TC_023 {
	
	
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");

            
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(2000); // wait to adjust layout

           
            WebElement carousel = driver.findElement(By.xpath("//div[contains(@class,'carousel')]"));
            if (carousel.isDisplayed()) {
                System.out.println("Carousel is visible in mobile view.");

                
                WebElement nextArrow = driver.findElement(By.xpath("//button[contains(@class,'next')]"));
                nextArrow.click();
                Thread.sleep(1000);
                System.out.println("Navigation works in mobile view.");
            } else {
                System.out.println("TEST FAILED: Carousel not visible in mobile view.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
