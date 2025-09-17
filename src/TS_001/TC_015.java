package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_015 {
	
	//VerifyMobileResponsiveness
	
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");

            
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(2000);

           
            if (driver.findElements(By.xpath("//button[contains(@class,'hamburger') or contains(@class,'menu')]")).size() > 0) {
                WebElement menuButton = driver.findElement(By.xpath("//button[contains(@class,'hamburger') or contains(@class,'menu')]"));
                menuButton.click();
                Thread.sleep(1000);

                if (driver.findElements(By.xpath("//nav")).size() > 0) {
                    System.out.println("TEST PASSED: Layout adjusts properly, navigation works in mobile view.");
                } else {
                    System.out.println("TEST FAILED: Navigation menu did not open in mobile view.");
                }
            } else {
                System.out.println("TEST FAILED: No mobile navigation/hamburger menu detected.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
