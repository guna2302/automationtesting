package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_005 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            
            WebElement bangleLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'Bangle') or contains(text(),'BANGLE')]")
            ));
            bangleLink.click();

            
            wait.until(ExpectedConditions.urlContains("Bangle"));
            
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("Bangle")) {
                System.out.println("PASS: Navigated to Bangle category page successfully.");
            } else {
                System.out.println("FAIL: Navigation to Bangle category page failed.");
            }

        } catch (Exception e) {
            System.out.println("ERROR: Unable to verify Bangle navigation - " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}


