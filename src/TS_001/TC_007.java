package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TC_007 {
	private static final String Sleep = null;

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		try {
			driver.get("http://localhost:5173/");
			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			WebElement ringsLink = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//a[contains(@href,'Rings') or contains(text(),'RINGS')]")));
			ringsLink.click();

			wait.until(ExpectedConditions.urlContains("Rings"));

			Thread.sleep(3000);

			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains("Rings")) {
				System.out.println("PASS: Navigated to Rings category page successfully.");
			} else {
				System.out.println("FAIL: Did not navigate to Rings category page.");
			}

		} catch (Exception e) {
			System.out.println("ERROR: Unable to verify Rings navigation - " + e.getMessage());
		} finally {
			driver.quit();
		}
	}
}
