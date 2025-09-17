package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TC_010 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

          
            WebElement deliveryButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'DELIVERY ADDRESS')]")
            ));
            deliveryButton.click();

           
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div[1]/div/nav/div[1]/div/div[3]/a[1]/button/span")
            ));

            System.out.println("PASS: Delivery address form/modal opened successfully.");

        } catch (Exception e) {
            System.out.println("FAIL: Delivery address form/modal did not open - " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

