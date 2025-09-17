package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TC_034 {
	
	//VerifyButtonHover
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000);

            
            WebElement viewMoreBtn = driver.findElement(By.xpath("//button[text()='VIEW MORE'] | //a[text()='VIEW MORE']"));

           
            String beforeHover = viewMoreBtn.getCssValue("background-color");
            System.out.println("Before Hover: " + beforeHover);

          
            Actions actions = new Actions(driver);
            actions.moveToElement(viewMoreBtn).perform();
            Thread.sleep(1000); 

            
            String afterHover = viewMoreBtn.getCssValue("background-color");
            System.out.println("After Hover: " + afterHover);

           
            if (!beforeHover.equals(afterHover)) {
                System.out.println("Hover effect is working as expected ✅");
            } else {
                System.out.println("Hover effect did NOT work ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}