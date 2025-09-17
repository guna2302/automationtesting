package TS_001;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_001 {

	public static void main(String[] args) throws InterruptedException {
		
		//Verify the page loads successfully
		
		 System.setProperty("webdriver.chrome.driver ", 
				 "C:\\Users\\mguna\\Downloads\\chromedriver-win64\\chromedriver-win64");
	        WebDriver driver = new ChromeDriver();

	        driver.get("http://localhost:5173/"); 

	        Thread.sleep(3000);
	        
	        System.out.println("Current URL: " + driver.getCurrentUrl());
	        System.out.println("Page Title: " + driver.getTitle());
	        

	        if (driver.getCurrentUrl().equals("http://localhost:5173/")) {
	            System.out.println("Page loaded successfully ");
	        } else {
	            System.out.println("Page failed to load ");
	        }

	        driver.quit();
	    }

	}


