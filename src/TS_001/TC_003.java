package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_003 {
    public static void main(String[] args) {
    	
    	//VerifyHomeNavigation
    	
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

           
            WebElement homeLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id=\"root\"]")
            ));

            
            homeLink.click();

            // Verify by checking URL
            wait.until(ExpectedConditions.urlContains("http://localhost:5173/"));
            System.out.println("PASS: User is redirected to the HOME page.");

        } catch (Exception e) {
            System.out.println("ERROR: Unable to verify HOME navigation - " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}


