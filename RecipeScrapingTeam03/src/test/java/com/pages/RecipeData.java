package com.pages;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

import com.baseClass.BaseTest;
import com.baseClass.baseMethods;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;


public class RecipeData {

    private static WebDriver driver;

    public RecipeData(WebDriver driver) {
        this.driver = driver;
    }

    // Step 1: Loop through all top-level cards
   
   
    	
    public static void extractAllCards(WebDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement firstCard = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'col-sm-6 col-md-4 col-lg-3')]//a[@href='/recipes-for-Vitamin-B12-Cobalamin-Rich-Foods-1152']")
            ));

            // scroll roughly to avoid fixed header
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,100);");

            // use Actions to hover and click
            new Actions(driver).moveToElement(firstCard).click().perform();
            baseMethods.handleAdIfPresent(driver);
            System.out.println("✅ First card clicked successfully!");

        } catch (Exception e) {
            System.out.println("❌ Failed to click the first card: " + e.getMessage());
        }
        
        extractGreenCardRecipes();
    }
   

    // Step 2: Extract all green cards inside a top-level card
    public static void extractGreenCardRecipes() {
    	
    	    // Locate the first recipe card
    	    WebElement firstCard = driver.findElement(
    	            By.xpath("(//div[contains(@class,'recipe-l-screen') and contains(@class,'recipe-card')])[1]"));

    	    // Extract recipe name from <a>
    	    WebElement link = firstCard.findElement(By.xpath(".//a[contains(@class,'recipe-title')]"));
    	    String recipeName = link.getText().trim();

    	    // Extract recipe ID from child div
    	    WebElement idElement = firstCard.findElement(By.xpath(".//div[contains(@class,'col-md-2 text-center')]"));
    	    String recipeID = idElement.getText().trim();

    	    System.out.println("First Recipe Name: " + recipeName);
    	    System.out.println("First Recipe ID: " + recipeID);
    	}
    
//        List<WebElement> greenCards = driver.findElements(By.xpath("//div[contains(@class,'green-card')]"));
//
//        for (WebElement green : greenCards) {
//            WebElement link = green.findElement(By.tagName("a"));
//            String href = link.getAttribute("href");
//
//            String recipeID = href.substring(href.lastIndexOf("-") + 1);
//            String recipeName = href.substring(href.lastIndexOf("/") + 1, href.lastIndexOf("-")).replace("-", " ");
//
//            List<String> ingredients = extractIngredients();
//
//            System.out.println("Recipe Name: " + recipeName);
//            System.out.println("Recipe ID: " + recipeID);
//            System.out.println("Ingredients: " + ingredients);
//            System.out.println("-----");
//        }
//    }

    // Extract ingredients from a recipe page
    public static List<String> extractIngredients() {
        List<WebElement> ingredientElements = driver.findElements(
                By.xpath("//div[@id='rcpinglist']//span[@itemprop='recipeIngredient']"));
        List<String> Webingredients = new ArrayList<>();
        for (WebElement ing : ingredientElements) {
            Webingredients.add(ing.getText().trim());
        }
        return Webingredients;
    }

}

