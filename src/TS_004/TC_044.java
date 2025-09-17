package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_044 {
	
	//VerifyAddToCartButtonColor
	
    public static void main(String[] args) {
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

           
            String bgColor = addToCartBtn.getCssValue("background-color");
            System.out.println("AddToCart button background color: " + bgColor);

           
            if (bgColor.equals("rgba(0, 128, 0, 1)") || bgColor.equals("rgb(0, 128, 0)")) {
                System.out.println("Button color is green ✅");
            } else {
                System.out.println("Button color is NOT green ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
