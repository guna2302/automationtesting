package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC_006 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		try {
			driver.get("http://localhost:5173/");
			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));

			WebElement coinsLink = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//a[contains(@href,'Coins') or contains(text(),'COINS')]")));
			coinsLink.click();

			wait.until(ExpectedConditions.urlContains("Coins"));

			Thread.sleep(3000);

			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains("Coins")) {
				System.out.println("PASS: Navigated to Coins category page successfully.");
			} else {
				System.out.println("FAIL: Navigation to Coins category page failed.");
			}

		} catch (Exception e) {
			System.out.println("ERROR: Unable to verify Coins navigation - " + e.getMessage());
		} finally {
			driver.quit();
		}
	}
}
