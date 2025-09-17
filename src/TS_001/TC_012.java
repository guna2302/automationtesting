package TS_001;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_012 {
	
	//VerifyOfferButton
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/");
            driver.manage().window().maximize();

            
            WebElement offerButton = driver.findElement(By.xpath("//button[contains(text(),'OFFER')] | //a[contains(text(),'OFFER')]"));
            offerButton.click();

           
            Thread.sleep(2000);

            
            if (driver.getCurrentUrl().toLowerCase().contains("offer") || 
                driver.getTitle().toLowerCase().contains("offer")) {
                System.out.println("TEST PASSED: Navigated to offers/promotions page successfully.");
            } else {
                System.out.println("TEST FAILED: Did not navigate to offers/promotions page.");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

