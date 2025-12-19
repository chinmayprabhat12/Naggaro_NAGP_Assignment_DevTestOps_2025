

package com.test.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.nagp.selenium.assignment.base.BaseTest;
import com.nagp.selenium.assignment.excel.ExcelDataProvider;
import com.nagp.selenium.assignment.pages.HomePage;
import com.nagp.selenium.assignment.pages.ProductPage;
import com.nagp.selenium.assignment.pages.SearchResultsPage;

public class ProductTest extends BaseTest {

    @Test(dataProvider = "productData", dataProviderClass = ExcelDataProvider.class)
    public void testProductDetailsDisplay(String product) {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);

        homePage.navigateToHomePage();
        homePage.searchForProduct(product);
        
        // Wait for search results
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Click on first search result
        searchResultsPage.clickFirstSearchResult();
        
        // Switch to new tab if opened
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        
        // Wait for product page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String productTitle = productPage.getProductTitle();
        String productPrice = productPage.getProductPrice();

        System.out.println("Product Title: " + productTitle);
        System.out.println("Product Price: " + productPrice);
        
        Assert.assertNotNull(productTitle, "Product title should not be null");
        Assert.assertFalse(productTitle.isEmpty(), "Product title should not be empty");
        Assert.assertNotNull(productPrice, "Product price should not be null");
        Assert.assertFalse(productPrice.isEmpty(), "Product price should not be empty");
    }

    @Test(dataProvider = "productData", dataProviderClass = ExcelDataProvider.class)
    public void testAddToCartFunctionality(String product) {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);

        homePage.navigateToHomePage();
        homePage.searchForProduct(product);
        
        // Wait for search results
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Click on first search result
        searchResultsPage.clickFirstSearchResult();
        
        // Switch to new tab if opened
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        
        // Wait for product page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        productPage.addToCart();

        boolean isAdded = productPage.isAddedToCart();
        System.out.println("Add to cart result: " + isAdded);
        Assert.assertTrue(isAdded, "Product should be added to cart successfully");
    }
}