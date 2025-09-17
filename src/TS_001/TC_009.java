package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TC_009 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Click on ABOUT US / LEGACY link
            WebElement aboutLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'legacy') or text()='ABOUT US']")
            ));
            aboutLink.click();

            // Wait for URL to change
            wait.until(ExpectedConditions.urlContains("legacy"));

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.toLowerCase().contains("legacy")) {
                System.out.println("PASS: Navigated to About Us page successfully.");
            } else {
                System.out.println("FAIL: Did not navigate to About Us page.");
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}


