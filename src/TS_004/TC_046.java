package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_046 {
	
	//VerifyProductImageAltText 
	
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/Earings"); 
            driver.manage().window().maximize();

           
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement productImage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//img[contains(@class,'earings-image')]")
                    )
            );

            
            String altText = productImage.getAttribute("alt");

            if (altText != null && !altText.isEmpty()) {
                System.out.println("Alt text is present ✅ (" + altText + ")");
            } else {
                System.out.println("Alt text NOT found ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
