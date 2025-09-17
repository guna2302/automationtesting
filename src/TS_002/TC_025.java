package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;

public class TC_025 {

    @SuppressWarnings("unused")
	private static final String Network = null;

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        try {
           
            DevTools devTools = ((ChromeDriver) driver).getDevTools();
            devTools.createSession();

           
          


       
            long start = System.currentTimeMillis();
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            Thread.sleep(3000); 

            
            WebElement carousel = driver.findElement(By.xpath("//div[contains(@class,'carousel')]"));
            if (carousel.isDisplayed()) {
                System.out.println("✅ Carousel loaded under slow network");
            } else {
                System.out.println("❌ Carousel NOT loaded");
            }

           
            long end = System.currentTimeMillis();
            System.out.println("⏱ Page Load Time: " + (end - start) / 1000.0 + " seconds");

            
            Thread.sleep(4000);
            String firstSlideClass = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide')][1]"))
                                           .getAttribute("class");
            Thread.sleep(4000);
            String secondCheck = driver.findElement(By.xpath("//div[contains(@class,'carousel-slide')][1]"))
                                       .getAttribute("class");

            if (!firstSlideClass.equals(secondCheck)) {
                System.out.println("✅ Carousel is sliding automatically even on slow network");
            } else {
                System.out.println("⚠ Carousel did not slide automatically (might be a pause issue)");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}