package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_029 {
	
	//VerifyImageLoad
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000); 

            
            WebElement image = driver.findElement(By.xpath("//img[@alt='Woman with Jewelry']"));

            
            if (image.isDisplayed()) {
                System.out.println("Image is displayed ✅");

                
                Boolean imageLoaded = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return arguments[0].complete && typeof arguments[0].naturalWidth != \"undefined\" && arguments[0].naturalWidth > 0", image);

                if (imageLoaded) {
                    System.out.println("Image loaded correctly and looks clear ✅");
                } else {
                    System.out.println("Image failed to load properly ❌");
                }

            } else {
                System.out.println("Image not displayed ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
