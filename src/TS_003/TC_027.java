package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class TC_027 {
	
	//VerifySectionTitle
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000); 

           
            WebElement sectionTitle = driver.findElement(By.xpath("//*[text()='Traditional Design']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sectionTitle);
            Thread.sleep(500);

           
            if (sectionTitle.isDisplayed()) {
                System.out.println("Title is visible ✅");
            } else {
                System.out.println("Title is NOT visible ❌");
            }

           
            String actualText = sectionTitle.getText().trim();
            String expectedText = "Traditional Design";

            if (actualText.equals(expectedText)) {
                System.out.println("Title is spelled correctly ✅");
            } else {
                System.out.println("Title has typo ❌ (Found: '" + actualText + "')");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
