package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_058 {
	
	//VerifyMyCartTitle
	
    public static void main(String[] args) {
       
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\mguna\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

           
            driver.get("http://localhost:5173/cart");  
            driver.manage().window().maximize();

          
            WebElement myCartTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h1[contains(text(),'My Cart')]")
            ));

           
            if (myCartTitle.isDisplayed()) {
                System.out.println("✅ TEST PASSED: 'My Cart' title is present and visible.");
            } else {
                System.out.println("❌ TEST FAILED: 'My Cart' title is not visible.");
            }

        } catch (Exception e) {
            System.out.println("❌ TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}