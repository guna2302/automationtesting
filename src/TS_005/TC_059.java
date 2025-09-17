package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_059 {
	
	//VerifyDynamicTotal
	
    public static void main(String[] args) {
        
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\mguna\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

           
            driver.get("http://localhost:5173/"); 
            driver.manage().window().maximize();

            // 2. Locate total price element
            WebElement totalElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[@class='cart-total']") 
            ));
            String initialTotal = totalElement.getText();
            System.out.println("Initial Total: " + initialTotal);

            
            WebElement plusButton = driver.findElement(By.xpath("//button[contains(@class,'increase-qty')]")); 
            plusButton.click();

           
            Thread.sleep(1500); 

            String updatedTotal = totalElement.getText();
            System.out.println("Updated Total: " + updatedTotal);

          
            if (!initialTotal.equals(updatedTotal)) {
                System.out.println("✅ TEST PASSED: Total updated dynamically after quantity change.");
            } else {
                System.out.println("❌ TEST FAILED: Total did not update dynamically.");
            }

        } catch (Exception e) {
            System.out.println("❌ TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
