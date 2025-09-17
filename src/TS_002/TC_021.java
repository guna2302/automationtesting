package TS_002;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TC_021 {
	
	
	
    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            Thread.sleep(2000);

            
            List<WebElement> dots = driver.findElements(By.xpath("//button[contains(@class,'dot')] | //li[contains(@class,'dot')]"));

            if (dots.size() == 0) {
                System.out.println("TEST FAILED: No dot indicators found.");
                return;
            }

            System.out.println("Total Dots Found: " + dots.size());

            
            String previousSlideContent = "";
            boolean allDotsWorked = true;

            for (int i = 0; i < dots.size(); i++) {
                WebElement dot = dots.get(i);
                dot.click();
                Thread.sleep(1500);

                
                WebElement activeSlide = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide') and contains(@class,'active')]"));
                String currentSlideContent = activeSlide.getAttribute("outerHTML");

                System.out.println("Dot " + (i + 1) + " clicked, active slide content captured.");

                if (currentSlideContent.equals(previousSlideContent)) {
                    System.out.println("TEST FAILED: Clicking dot " + (i + 1) + " did not change slide.");
                    allDotsWorked = false;
                }
                previousSlideContent = currentSlideContent;
            }

            if (allDotsWorked) {
                System.out.println("TEST PASSED: Dot navigation worked as expected, all slides changed correctly.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
