package com.baseClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.baseClass.baseMethods;
import com.pages.RecipeData;

import com.utilities.PropertyFileReader;

public class BaseTest {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static void browsersetup() throws Throwable {
        if (tlDriver.get() == null) {
            ChromeOptions options = new ChromeOptions();
            // options for fast browser setup
            options.addArguments("--disable-popup-blocking","--disable-notifications","--disable-extensions");
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);

            tlDriver.set(new ChromeDriver(options));
            openWebsite(); // this should only navigate, not click anything
        }
    }

    public static void openWebsite() throws Throwable {
        WebDriver driver = getDriver();
        driver.get(PropertyFileReader.getGlobalValue("url"));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        // wait for main menu
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        //click main menu
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='menu d-flex align-items-center']"))).click();
        //click Categories Dropdown
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'dropdown-toggle') and normalize-space(text())='Categories']"))).click();
      //click view all categories
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'dropdown-item') and normalize-space(text())='View All Category']"))).click();

        // remove ads/overlays
        baseMethods.handleAdIfPresent(driver);
    }

   
    public static WebDriver getDriver() throws Throwable {
        if (tlDriver.get() == null) {
            browsersetup();
        }
        return tlDriver.get();
    }
    public static void tearDown() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }
}
