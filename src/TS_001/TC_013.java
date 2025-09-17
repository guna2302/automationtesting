package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_013 {
	
	//VerifySearchBar
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

           
            WebElement searchBar = driver.findElement(By.xpath("//input[@type='search' or @placeholder='Search']"));
            searchBar.sendKeys("ring");
            searchBar.sendKeys(Keys.ENTER);

           
            Thread.sleep(2000);

           
            if (driver.findElements(By.xpath("//div[contains(@class,'product-card')]")).size() > 0) {
                System.out.println("TEST PASSED: Relevant search results displayed.");
            } else {
                System.out.println("TEST FAILED: Search results not displayed or incorrect.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
