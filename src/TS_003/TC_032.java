package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class TC_032 {
	
	//VerifyViewMoreButtonFunctionality 
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000); 

           
            WebElement viewMoreBtn = driver.findElement(By.xpath("//button[text()='VIEW MORE'] | //a[text()='VIEW MORE']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", viewMoreBtn);
            Thread.sleep(500);

           
            if (viewMoreBtn.isDisplayed()) {
                System.out.println("Button is visible ✅");

                
                viewMoreBtn.click();
                Thread.sleep(2000); 

               
                String currentUrl = driver.getCurrentUrl();
                if (currentUrl.contains("traditional-design")) { 
                    System.out.println("Button functionality works: Redirected correctly ✅");
                } else {
                    System.out.println("Button clicked but did not redirect correctly ❌ Current URL: " + currentUrl);
                }

            } else {
                System.out.println("Button is NOT visible ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
