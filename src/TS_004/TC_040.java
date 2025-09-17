package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_040 {
	
	//VerifyProductPrice
	
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/Earings"); // Replace with actual product page URL
            driver.manage().window().maximize();

           
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement productPrice = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//span[contains(@class,'product-price')]")
                    )
            );

          
            if (productPrice.isDisplayed()) {
                System.out.println("Product price is visible ✅");
            } else {
                System.out.println("Product price is NOT visible ❌");
            }

           
            String expectedPrice = "Rs.35000";
            String actualPrice = productPrice.getText().trim();
            if (actualPrice.equals(expectedPrice)) {
                System.out.println("Product price is displayed correctly ✅ (" + actualPrice + ")");
            } else {
                System.out.println("Product price mismatch ❌ (Found: '" + actualPrice + "')");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

