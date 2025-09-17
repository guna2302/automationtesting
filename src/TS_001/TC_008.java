package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TC_008 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            WebElement allJewelleryLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'All') ]")
            ));
            allJewelleryLink.click();

           
            wait.until(ExpectedConditions.urlContains("All"));
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.toLowerCase().contains("all")) {
                System.out.println("PASS: Navigated to All Jewellery listing page successfully.");
            } else {
                System.out.println("FAIL: Did not navigate to All Jewellery listing page.");
            }

        } catch (Exception e) {
            System.out.println("ERROR: Unable to verify All Jewellery navigation - " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

