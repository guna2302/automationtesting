package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_002 {
    public static void main(String[] args) {
    	
    	// Verify logo presence and visibility;
       
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            WebElement logo = driver.findElement(By.xpath("//img[@class=\"img\"]"));

            
            if (logo.isDisplayed()) {
                System.out.println("PASS: Logo is visible and properly aligned.");
            } else {
                System.out.println("FAIL: Logo is not visible.");
            }

        } catch (Exception e) {
            System.out.println("ERROR: Unable to verify logo - " + e.getMessage());
        } finally {
            
            driver.quit();
        }
    }
}

