package TS_001;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_016{
	
	// VerifyPageLoadSpeed
	
    public static void main(String[] args) {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            
            long startTime = System.currentTimeMillis();

            
            driver.get("http://localhost:5173/");

           
            long endTime = System.currentTimeMillis();

           
            long loadTime = endTime - startTime;
            System.out.println("Page Load Time: " + loadTime + " ms");

            
            if (loadTime >= 2000 && loadTime <= 4000) {
                System.out.println("TEST PASSED: Page loaded within acceptable time (2-4 sec).");
            } else {
                System.out.println("TEST FAILED: Page load time out of range (Took " + (loadTime / 1000.0) + " sec).");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
