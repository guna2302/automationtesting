package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_019 {
	
	//VerifyCarouselAutoSlide 
	
    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            Thread.sleep(2000);

           
            WebElement firstActiveSlide = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide') and contains(@class,'active')]"));
            String firstSlideContent = firstActiveSlide.getAttribute("outerHTML");

            System.out.println("First active slide: " + firstSlideContent);

          
            Thread.sleep(6000);

            
            WebElement secondActiveSlide = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide') and contains(@class,'active')]"));
            String secondSlideContent = secondActiveSlide.getAttribute("outerHTML");

            if (!firstSlideContent.equals(secondSlideContent)) {
                System.out.println("TEST PASSED: Carousel slides changed automatically as expected.");
            } else {
                System.out.println("TEST FAILED: Carousel did not slide automatically.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}