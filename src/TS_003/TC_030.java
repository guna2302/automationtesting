package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_030 {
	
	//VerifyImageTextLayout
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000);

          
            WebElement container = driver.findElement(By.xpath("//div[contains(@class,'image-text-container')]"));

            WebElement image = container.findElement(By.tagName("img"));
            WebElement text = container.findElement(By.xpath(".//p | .//h2"));
            WebElement button = container.findElement(By.tagName("button"));

           
            int imgX = image.getLocation().getX();
            int textX = text.getLocation().getX();
            int btnX = button.getLocation().getX();

            System.out.println("Image X: " + imgX + ", Text X: " + textX + ", Button X: " + btnX);

            
            if (imgX < textX && textX < btnX) {
                System.out.println("TEST PASSED: Layout appears aligned and well-structured ✅");
            } else {
                System.out.println("TEST FAILED: Layout misaligned ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
