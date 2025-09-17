package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_045 {
	
	//VerifyAddToCartFunctionality
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            WebElement addToCartBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//button[contains(@class,'add-to-cart')]")
                    )
            );

            
            addToCartBtn.click();
            System.out.println("Clicked AddToCart button ✅");

         
            Thread.sleep(2000);

            WebElement cartCount = driver.findElement(By.xpath("//span[contains(@class,'cart-count')]"));
            String countText = cartCount.getText().trim();

            if (!countText.equals("0") && !countText.isEmpty()) {
                System.out.println("Cart updated successfully ✅ (Items in cart: " + countText + ")");
            } else {
                System.out.println("Cart did NOT update ❌ (Items in cart: " + countText + ")");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
