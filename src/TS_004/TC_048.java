package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_048 {
	
	//VerifyProductCardResponsiveness
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/earings"); 

            
            driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 667));
            Thread.sleep(2000); 

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement productCard = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(@class,'earring-card')]")
                    )
            );

            if (productCard.isDisplayed()) {
                System.out.println("Product card is visible ✅");
                System.out.println("Responsive layout appears correct on mobile view ✅");
            } else {
                System.out.println("Product card is NOT visible ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
