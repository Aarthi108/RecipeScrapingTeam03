package com.baseClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class baseMethods {
	
	
	
	private WebDriver driver;
	 public baseMethods(WebDriver driver) {
        this.driver = driver;
    }
	
	 public static String getRecipeId(WebDriver driver, WebElement card) {
	        
	        WebElement idElement = card.findElement(By.xpath(".//div[contains(@class,'col-md-2 text-center')]"));
	        return idElement.getText().trim();
	    }
			
		//return recipID;
	   
	 public static String getRecipeName(WebDriver driver, WebElement card) {
	        WebElement link = card.findElement(By.xpath(".//a[contains(@class,'recipe-title')]"));
	        return link.getText().trim();
	    }
			
	
	   
	    public static void handleAdIfPresent(WebDriver driver) {
	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	            // Step 1: Hide ad iframes
	            List<WebElement> adFrames = driver.findElements(By.xpath("//iframe[contains(@id,'aswift')]"));
	            for (WebElement frame : adFrames) {
	                ((org.openqa.selenium.JavascriptExecutor) driver)
	                        .executeScript("arguments[0].style.display='none';", frame);
	            }

	            // Step 2: Hide ad overlays
	            List<WebElement> overlays = driver.findElements(By.xpath("//div[contains(@id,'google_ads_iframe')]"));
	            for (WebElement overlay : overlays) {
	                ((org.openqa.selenium.JavascriptExecutor) driver)
	                        .executeScript("arguments[0].style.display='none';", overlay);
	            }

	            Thread.sleep(1000);
	            System.out.println("Ads/overlays removed successfully");
	        } catch (Exception e) {
	            System.out.println("No ads or overlays present");
	        }
	    }
	
	
	    public static void handlePagination(WebDriver driver) {
	        // run until no Next button
	        while (true) {
	            // ---- do your scraping here ----
	            System.out.println("Scraping this page...");

	            // find Next button using xpath
	            List<WebElement> nextBtn = driver.findElements(
	                By.xpath("//ul[@class='pagination']//a[normalize-space(text())='Next']")
	            );

	            if (nextBtn.size() > 0) {
	                // Next button is there → click it
	                WebElement next = nextBtn.get(0);
	                next.click();

	                // wait 2 seconds for page to load
	                try { Thread.sleep(2000); } catch (InterruptedException e) {}
	            } else {
	                // No Next button → stop loop
	                System.out.println("No more pages.");
	                break;
	            }
	        }
	    }


}
