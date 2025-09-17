package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_047 {
	
	//VerifyAddToCartHoverEffect
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            WebElement addToCartBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(@class,'earring-card')]//button[contains(@class,'add-to-cart')]")
                    )
            );

         
            String colorBeforeHover = addToCartBtn.getCssValue("background-color");
            System.out.println("Before hover: " + colorBeforeHover);

           
            Actions actions = new Actions(driver);
            actions.moveToElement(addToCartBtn).perform();
            Thread.sleep(1000); 

          
            String colorAfterHover = addToCartBtn.getCssValue("background-color");
            System.out.println("After hover: " + colorAfterHover);

           
            if (!colorBeforeHover.equals(colorAfterHover)) {
                System.out.println("Hover effect is working ✅");
            } else {
                System.out.println("Hover effect NOT working ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
