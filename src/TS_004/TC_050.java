package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_050 {
	
	//VerifyProductNameClick
	
    public static void main(String[] args) {
        
       
               
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            WebElement productTitle = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//h2[contains(text(),'Casting Stud')]")
                    )
            );

            
            if (productTitle.isEnabled()) {
                System.out.println("Product title is clickable ✅");

                
                productTitle.click();

                
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//div[contains(@class,'product-detail')]")
                        )
                );

                System.out.println("Redirected to product details page ✅");

            } else {
                System.out.println("Product title is NOT clickable ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
