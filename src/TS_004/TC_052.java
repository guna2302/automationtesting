package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_052 {
	
	//VerifyColorContrast
	
    public static void main(String[] args) {
        

        WebDriver driver = new ChromeDriver();

        try {
           
            driver.get("http://localhost:5173/earings"); 
            driver.manage().window().maximize();

           
            WebElement element = driver.findElement(By.xpath("//div[contains(@class,'earring-card')]//button[contains(@class,'add-to-cart')]"));

            // 3. Get CSS colors
            String fgColor = element.getCssValue("color"); 
            String bgColor = element.getCssValue("background-color");

            System.out.println("Foreground color: " + fgColor);
            System.out.println("Background color: " + bgColor);

            int[] fgRGB = rgbaToRGB(fgColor);
            int[] bgRGB = rgbaToRGB(bgColor);

           
            double contrastRatio = getContrastRatio(fgRGB, bgRGB);
            System.out.println("Contrast ratio: " + contrastRatio);

            if (contrastRatio >= 4.5) { 
                System.out.println("Contrast meets WCAG guidelines ✅");
            } else {
                System.out.println("Contrast does NOT meet WCAG guidelines ❌");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    
    private static int[] rgbaToRGB(String color) {
        color = color.replace("rgba(", "").replace("rgb(", "").replace(")", "");
        String[] parts = color.split(",");
        int r = Integer.parseInt(parts[0].trim());
        int g = Integer.parseInt(parts[1].trim());
        int b = Integer.parseInt(parts[2].trim());
        return new int[]{r, g, b};
    }

    
    private static double getLuminance(int[] rgb) {
        double r = rgb[0] / 255.0;
        double g = rgb[1] / 255.0;
        double b = rgb[2] / 255.0;

        r = (r <= 0.03928) ? r / 12.92 : Math.pow(((r + 0.055) / 1.055), 2.4);
        g = (g <= 0.03928) ? g / 12.92 : Math.pow(((g + 0.055) / 1.055), 2.4);
        b = (b <= 0.03928) ? b / 12.92 : Math.pow(((b + 0.055) / 1.055), 2.4);

        return 0.2126 * r + 0.7152 * g + 0.0722 * b;
    }

    // Compute contrast ratio
    private static double getContrastRatio(int[] rgb1, int[] rgb2) {
        double L1 = getLuminance(rgb1);
        double L2 = getLuminance(rgb2);
        double lighter = Math.max(L1, L2);
        double darker = Math.min(L1, L2);
        return (lighter + 0.05) / (darker + 0.05);
    }
}
