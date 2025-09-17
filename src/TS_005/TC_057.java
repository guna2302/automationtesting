package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TC_057 {
	
	//VerifyCurrencySymbol
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

          
            driver.get("http://localhost:5173/Bangles"); // Replace with actual earrings page URL
            driver.manage().window().maximize();

           
            List<WebElement> prices = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.xpath("//span[contains(@class,'product-price')]")
                    )
            );

            boolean allHaveRupeeSymbol = true;

            
            for (WebElement price : prices) {
                String priceText = price.getText();
                System.out.println("Found price: " + priceText);

                if (!priceText.contains("₹")) {
                    allHaveRupeeSymbol = false;
                    System.out.println("❌ Currency symbol missing for price: " + priceText);
                }
            }

            if (allHaveRupeeSymbol) {
                System.out.println("✅ All prices use ₹ symbol consistently");
            } else {
                System.out.println("⚠ Some prices do not have the ₹ symbol");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
