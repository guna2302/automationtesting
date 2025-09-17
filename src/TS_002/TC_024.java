package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TC_024 {
	
	
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            Thread.sleep(2000);

            
            WebElement firstSlide = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide')][1]"));
            String beforeHover = firstSlide.getAttribute("class");

           
            Actions actions = new Actions(driver);
            actions.moveToElement(firstSlide).perform();

            
            Thread.sleep(5000); 
            String afterHover = firstSlide.getAttribute("class");

            if (beforeHover.equals(afterHover)) {
                System.out.println("Carousel paused on hover ✅");
            } else {
                System.out.println("Carousel did NOT pause on hover ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}