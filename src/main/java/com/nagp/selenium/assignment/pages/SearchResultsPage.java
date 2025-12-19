
package com.nagp.selenium.assignment.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.nagp.selenium.assignment.base.BasePage;

public class SearchResultsPage extends BasePage {

    @FindBy(xpath = "//div[@data-tkid]//a | //div[contains(@class, '_1AtVbE')]//a | //a[contains(@href, '/p/')]")
    private List<WebElement> searchResults;

    @FindBy(xpath = "//div[text()='₹' or contains(text(), '₹')] | //div[contains(@class, '_30jeq3')] | //span[contains(@class, 'price')]")
    private List<WebElement> productPrices;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void clickFirstSearchResult() {
        if (searchResults.size() > 0) {
            waitForElement(searchResults.get(0));
            click(searchResults.get(0));
        } else {
            throw new RuntimeException("No search results found");
        }
    }

    public String getFirstProductPrice() {
        if (productPrices.size() > 0) {
            waitForElement(productPrices.get(0));
            return getText(productPrices.get(0));
        }
        return "Price not found";
    }

    public int getSearchResultsCount() {
        return searchResults.size();
    }
}