package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_041 {
	
	//VerifyEarringPriceFormat
	
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement priceElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//span[contains(@class,'earring-price')]") 
                    )
            );

           
            if (priceElement.isDisplayed()) {
                System.out.println("Earring price is visible ✅");
            } else {
                System.out.println("Earring price is not visible ❌");
            }

            
            String priceText = priceElement.getText().trim();
            if (priceText.matches("^Rs\\.\\d{1,7}$")) { 
                System.out.println("Earring price format is correct ✅ (" + priceText + ")");
            } else {
                System.out.println("Earring price format is incorrect ❌ (Found: '" + priceText + "')");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}