package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_043 {
	
	//VerifyAddToCartButtonText
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement addToCartBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//button[contains(@class,'add-to-cart') or contains(text(),'AddToCart')]")
                    )
            );

          
            String actualText = addToCartBtn.getText().trim();
            System.out.println("Button text: '" + actualText + "'");

            if (actualText.equals("Add to Cart") || actualText.equals("AddToCart")) {
                System.out.println("Button text is correct ✅");
            } else {
                System.out.println("Button text is incorrect ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
