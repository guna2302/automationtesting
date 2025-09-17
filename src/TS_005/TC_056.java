package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_056 {
	
	//VerifyNegativeQuantity 
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            driver.get("http://localhost:5173/earings"); // Replace with actual page URL
            driver.manage().window().maximize();

          
            WebElement addToCartBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'earring-card')]//button[contains(@class,'add-to-cart')]")
                    )
            );
            addToCartBtn.click();
            Thread.sleep(1000);

           
            WebElement cartIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(@class,'cart-icon')]")
                    )
            );
            cartIcon.click();
            Thread.sleep(1000);

            
            WebElement qtyInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//input[contains(@class,'product-quantity')]")
                    )
            );

            
            WebElement minusBtn = driver.findElement(
                    By.xpath("//button[contains(@class,'quantity-decrease')]")
            );

            
            for (int i = 0; i < 3; i++) {
                minusBtn.click();
                Thread.sleep(500);
            }

            
            String finalQty = qtyInput.getAttribute("value").trim();

            if (finalQty.equals("1")) {
                System.out.println("PASS ✅ Quantity did not go below 1");
            } else {
                System.out.println("FAIL ❌ Quantity went below 1 (Found: " + finalQty + ")");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
