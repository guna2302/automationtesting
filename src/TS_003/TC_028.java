package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class TC_028 {
	
	//VerifyParagraphContent
	
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
            
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();
            Thread.sleep(2000);

           
            WebElement sectionTitle = driver.findElement(By.xpath("//*[text()='Traditional Design']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sectionTitle);
            Thread.sleep(500);

            
            WebElement paragraph = driver.findElement(By.xpath("//h2[text()='Traditional Design']/following-sibling::p"));
            String paragraphText = paragraph.getText().trim();
            System.out.println("Paragraph Text: \n" + paragraphText);

            
            if (!paragraphText.isEmpty()) {
                System.out.println("Paragraph is present ✅");
            } else {
                System.out.println("Paragraph is missing ❌");
            }

            
            if (paragraphText.contains("Trational")) {
                System.out.println("Detected typo: 'Trational' ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
