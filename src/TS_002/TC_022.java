package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class TC_022 {
	
	
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            Thread.sleep(2000);

            
            List<WebElement> slides = driver.findElements(By.xpath("//div[contains(@class,'carousel-slide')]"));

            if (slides.size() > 0) {
                System.out.println("Slides found: " + slides.size());
                for (WebElement slide : slides) {
                    String img = slide.findElement(By.tagName("img")).getAttribute("src");
                    String text = slide.getText();

                    if (img != null && !img.isEmpty() && text != null && !text.isEmpty()) {
                        System.out.println("Slide OK: Image and text present.");
                    } else {
                        System.out.println("Slide FAIL: Missing image or text.");
                    }
                }
            } else {
                System.out.println("TEST FAILED: No carousel slides found.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
