package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_038 {
	
	//VerifyProductName
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/Earings"); 
            driver.manage().window().maximize();
            Thread.sleep(2000);

            
            WebElement productName = driver.findElement(By.xpath("//h2[contains(@class,'product-title')]"));

            
            String expectedName = "Casting Stud";
            String actualName = productName.getText().trim();

            if (productName.isDisplayed()) {
                System.out.println("Product name is visible ✅");
                if (actualName.equals(expectedName)) {
                    System.out.println("Product name is displayed correctly ✅ (" + actualName + ")");
                } else {
                    System.out.println("Product name mismatch ❌ (Found: '" + actualName + "')");
                }
            } else {
                System.out.println("Product name not visible ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
        
    

