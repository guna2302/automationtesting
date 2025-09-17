package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_020 {
	
	//VerifyCarouselArrowNavigation
	
    public static void main(String[] args) throws InterruptedException {
       
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            Thread.sleep(2000);

           
            WebElement activeSlide = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide') and contains(@class,'active')]"));
            String firstSlideContent = activeSlide.getAttribute("outerHTML");

            
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'next') or contains(@class,'right')]"));
            rightArrow.click();
            Thread.sleep(2000);

           
            WebElement nextSlide = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide') and contains(@class,'active')]"));
            String secondSlideContent = nextSlide.getAttribute("outerHTML");

            
            if (!firstSlideContent.equals(secondSlideContent)) {
                System.out.println("Right arrow worked: Slide changed to next slide.");
            } else {
                System.out.println("Right arrow FAILED: Slide did not change.");
            }

            
            WebElement leftArrow = driver.findElement(By.xpath("//button[contains(@class,'prev') or contains(@class,'left')]"));
            leftArrow.click();
            Thread.sleep(2000);

            WebElement previousSlide = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide') and contains(@class,'active')]"));
            String thirdSlideContent = previousSlide.getAttribute("outerHTML");

            
            if (firstSlideContent.equals(thirdSlideContent)) {
                System.out.println("Left arrow worked: Returned to original slide.");
            } else {
                System.out.println("Left arrow FAILED: Did not return to original slide.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
