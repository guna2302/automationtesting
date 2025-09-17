package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TC_054 {
	
	//VerifyCartPriceQuantity 
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

          
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            
            WebElement firstProductAddBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'earring-card') and .//h2[text()='Flower Design']]//button[contains(@class,'add-to-cart')]")
                    )
            );
            firstProductAddBtn.click();
            Thread.sleep(1000);

            // 3. Open cart
            WebElement cartIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(@class,'cart-icon')]")
                    )
            );
            cartIcon.click();
            Thread.sleep(1000);

         
            List<WebElement> cartItems = driver.findElements(
                    By.xpath("//div[contains(@class,'cart-item')]")
            );

            for (WebElement item : cartItems) {
                WebElement priceElem = item.findElement(By.xpath(".//span[contains(@class,'product-price')]"));
                WebElement qtyElem = item.findElement(By.xpath(".//input[contains(@class,'product-quantity')]"));
                WebElement totalElem = item.findElement(By.xpath(".//span[contains(@class,'product-total')]"));

                String priceText = priceElem.getText().replaceAll("[^0-9]", ""); // remove currency symbols
                String qtyText = qtyElem.getAttribute("value").trim();
                String totalText = totalElem.getText().replaceAll("[^0-9]", "");

                int price = Integer.parseInt(priceText);
                int quantity = Integer.parseInt(qtyText);
                int total = Integer.parseInt(totalText);

                if (price * quantity == total) {
                    System.out.println("Item format correct: " + price + " x " + quantity + " = " + total + " ✅");
                } else {
                    System.out.println("Item format INCORRECT: " + price + " x " + quantity + " != " + total + " ❌");
                }
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
