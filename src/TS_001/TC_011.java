package TS_001;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_011{
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            // 1. Open Browser and go to URL
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            // 2. Click on the "LOGIN" button (find by text or class)
            WebElement loginButton = driver.findElement(By.xpath("//button[contains(text(),'LOGIN')]"));
            loginButton.click();

            // Wait for login page or modal to appear
            Thread.sleep(2000);

            // 3. Verify redirection or modal
            if (driver.getCurrentUrl().contains("login") || 
                driver.findElements(By.xpath("//div[contains(@class,'login-modal')]")).size() > 0) {
                System.out.println("TEST PASSED: Login page/modal opened successfully.");
            } else {
                System.out.println("TEST FAILED: Login page/modal did not open.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

