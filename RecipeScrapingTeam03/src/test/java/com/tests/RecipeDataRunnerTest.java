package com.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.baseClass.BaseTest;
import com.pages.RecipeData;

public class RecipeDataRunnerTest {

    private WebDriver driver;
    private RecipeData recipeData;

    @BeforeClass
    public void setup() throws Throwable {
        BaseTest.browsersetup();      // only once per class
        driver = BaseTest.getDriver();
        recipeData = new RecipeData(driver);
    }

    @Test
    public void scrapeRecipes() throws Throwable {
        RecipeData.extractAllCards(driver);// first card click
        System.out.println(" 1st card clicked");
        RecipeData.extractGreenCardRecipes();
        System.out.println("RecipeId, RecipeName and Ingredients fetched Successfully");
    }

    @AfterClass
    public void tearDown() {
        BaseTest.tearDown();
    }
}
