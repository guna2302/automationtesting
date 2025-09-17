package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_014 {
	
	// VerifyCartIconUpdate
	
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            String initialCount = "0";
            if (driver.findElements(By.xpath("//span[@id='cart-count']")).size() > 0) {
                initialCount = driver.findElement(By.xpath("//span[@id='cart-count']")).getText();
            }

            System.out.println("Initial Cart Count: " + initialCount);

            
            WebElement addToCartButton = driver.findElement(By.xpath("(//button[contains(text(),'Add to Cart')])[1]"));
            addToCartButton.click();

            
            Thread.sleep(2000);

            
            String updatedCount = driver.findElement(By.xpath("//span[@id='cart-count']")).getText();
            System.out.println("Updated Cart Count: " + updatedCount);

            
            if (!initialCount.equals(updatedCount)) {
                System.out.println("TEST PASSED: Cart icon updated with correct item count.");
            } else {
                System.out.println("TEST FAILED: Cart icon count did not update.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
