package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_036{
	
	//VerifyAccessibility
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000);

            
            WebElement image = driver.findElement(By.xpath("//img[@alt]")); // gets first image with alt

           
            String altText = image.getAttribute("alt");
            if (altText != null && !altText.isEmpty()) {
                System.out.println("Image has alt text ✅ (" + altText + ")");
            } else {
                System.out.println("Image is missing alt text ❌");
            }

            
            WebElement button = driver.findElement(By.xpath("//button"));
            String color = button.getCssValue("color"); // text color
            String bgColor = button.getCssValue("background-color"); // background color
            System.out.println("Button color: " + color + ", background: " + bgColor);
            System.out.println("Contrast needs manual or WCAG calculation to fully validate");

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
