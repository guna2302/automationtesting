package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_049 {
	
	//VerifyProductCardAlignment
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            WebElement productCard = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(@class,'earring-card')]")
                    )
            );

            WebElement title = productCard.findElement(By.xpath(".//h2[contains(@class,'product-title')]"));
            WebElement price = productCard.findElement(By.xpath(".//span[contains(@class,'earring-price')]"));
            WebElement addToCartBtn = productCard.findElement(By.xpath(".//button[contains(@class,'add-to-cart')]"));

            // 3. Get Y coordinates to check vertical alignment
            int imageBottomY = productCard.findElement(By.xpath(".//img[contains(@class,'earring-image')]")).getLocation().getY() +
                    productCard.findElement(By.xpath(".//img[contains(@class,'earring-image')]")).getSize().getHeight();
            int titleY = title.getLocation().getY();
            int priceY = price.getLocation().getY();
            int buttonY = addToCartBtn.getLocation().getY();

            System.out.println("Image bottom Y: " + imageBottomY);
            System.out.println("Title Y: " + titleY);
            System.out.println("Price Y: " + priceY);
            System.out.println("Button Y: " + buttonY);

            if (titleY > imageBottomY && priceY > titleY && buttonY > priceY) {
                System.out.println("Elements are aligned correctly under image ✅");
            } else {
                System.out.println("Elements are NOT aligned properly ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}