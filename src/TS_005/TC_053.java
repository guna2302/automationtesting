package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TC_053 {
	
	//VerifyAllProductsInCart
	
    public static void main(String[] args) throws InterruptedException {
       

        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

            // 2. Add first product: Flower Design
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

            
            List<WebElement> cartProducts = driver.findElements(
                    By.xpath("//div[contains(@class,'cart-item')]//span[contains(@class,'product-title')]")
            );

            boolean flowerFound = false;
            boolean bambeyFound = false;

            for (WebElement product : cartProducts) {
                String name = product.getText().trim();
                if (name.equals("Flower Design")) flowerFound = true;
                if (name.equals("Bambey Stud")) bambeyFound = true;
            }

            if (flowerFound && bambeyFound) {
                System.out.println("Both products are listed in cart ✅");
            } else {
                System.out.println("Products missing in cart ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
