package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TC_018 {
	
	//VerifyCarouselSlideCount 
	
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            Thread.sleep(2000);

            
            List<WebElement> slides = driver.findElements(By.xpath("//div[contains(@class,'carousel-slide')]"));

            int actualSlideCount = slides.size();
            int expectedSlideCount = 3; // <-- Change this value based on your expected number of slides

            System.out.println("Total Slides Found: " + actualSlideCount);

          
            if (actualSlideCount == expectedSlideCount) {
                System.out.println("TEST PASSED: Total slides matched the expected count (" + expectedSlideCount + ").");
            } else {
                System.out.println("TEST FAILED: Expected " + expectedSlideCount + " slides, but found " + actualSlideCount + ".");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
