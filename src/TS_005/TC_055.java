package TS_005;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TC_055 {
	
	//VerifyTotalCartValue
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            driver.get("http://localhost:5173/earings"); // Replace with actual page URL
            driver.manage().window().maximize();

            WebElement firstProductAddBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'earring-card') and .//h2[text()='Flower Design']]//button[contains(@class,'add-to-cart')]")
                    )
            );
            firstProductAddBtn.click();
            Thread.sleep(1000);

            
            WebElement secondProductAddBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'earring-card') and .//h2[text()='Bambey Stud']]//button[contains(@class,'add-to-cart')]")
                    )
            );
            secondProductAddBtn.click();
            Thread.sleep(1000);

          
            WebElement cartIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(@class,'cart-icon')]")
                    )
            );
            cartIcon.click();
            Thread.sleep(1000);

           
            List<WebElement> totals = driver.findElements(
                    By.xpath("//div[contains(@class,'cart-item')]//span[contains(@class,'product-total')]")
            );

            int sum = 0;
            for (WebElement totalElem : totals) {
                String totalText = totalElem.getText().replaceAll("[^0-9]", "");
                sum += Integer.parseInt(totalText);
            }

            System.out.println("Calculated sum of cart items: ₹" + sum);

            
            int expectedTotal = 24500 + 35000; 
            if (sum == expectedTotal) {
                System.out.println("Total cart value is correct ✅ (₹" + sum + ")");
            } else {
                System.out.println("Total cart value is incorrect ❌ Expected: ₹" + expectedTotal + ", Found: ₹" + sum);
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
