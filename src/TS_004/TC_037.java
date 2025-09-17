package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_037{
	
	//VerifyProductImage
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/product-page"); 
            driver.manage().window().maximize();
            Thread.sleep(2000);

            
            WebElement productImage = driver.findElement(By.xpath("//img[contains(@class,'product-image')]"));

           
            if (productImage.isDisplayed()) {
                System.out.println("Product image is visible ✅");

               
                Boolean imageLoaded = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", productImage);

                if (imageLoaded) {
                    System.out.println("Product image loaded correctly ✅");
                } else {
                    System.out.println("Product image failed to load ❌");
                }

            } else {
                System.out.println("Product image not visible ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
