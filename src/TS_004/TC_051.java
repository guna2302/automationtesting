package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_051 {
	
	//VerifyMultipleAddToCartClicks
	
    public static void main(String[] args) throws InterruptedException {
        // Set ChromeDriver path
        
               

        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/earings"); // Replace with actual page URL
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

           
            WebElement addToCartBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(@class,'earring-card')]//button[contains(@class,'add-to-cart')]")
                    )
            );

            
            int clicks = 3; // number of times to click
            for (int i = 1; i <= clicks; i++) {
                addToCartBtn.click();
                System.out.println("Clicked AddToCart button " + i + " time(s)");
                Thread.sleep(1000);
            }

          
            WebElement cartCount = driver.findElement(By.xpath("//span[contains(@class,'cart-count')]"));
            String countText = cartCount.getText().trim();

            if (!countText.isEmpty() && Integer.parseInt(countText) >= clicks) {
                System.out.println("Cart updated correctly ✅ Items in cart: " + countText);
            } else {
                System.out.println("Cart did NOT update correctly ❌ Items in cart: " + countText);
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

