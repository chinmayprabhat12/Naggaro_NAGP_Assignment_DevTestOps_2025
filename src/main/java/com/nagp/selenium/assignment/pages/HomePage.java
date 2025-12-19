

package com.nagp.selenium.assignment.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.nagp.selenium.assignment.base.BasePage;
import com.nagp.selenium.assignment.config.ConfigReader;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[text()='Login'] | //span[text()='Login'] | //button[text()='Login'] | //div[text()='Login']")
    private WebElement signInButton;

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(xpath = "//button[contains(text(), '✕') or @class='_2KpZ6l _2doB4z']")
    private WebElement closeLoginPopup;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToHomePage() {
        driver.get(ConfigReader.getProperty("base.url"));
        // Close the login popup if it appears
        try {
            Thread.sleep(2000);
            if (closeLoginPopup.isDisplayed()) {
                closeLoginPopup.click();
            }
        } catch (Exception e) {
            // Popup not found, continue
        }
    }

    public void clickSignIn() {
        try {
            click(signInButton);
        } catch (Exception e) {
            // If sign in button not found, maybe login popup is already showing
            System.out.println("Sign in button not found, might be already on login popup");
        }
    }

    public void searchForProduct(String productName) {
        type(searchBox, productName);
        searchBox.sendKeys(Keys.ENTER);
    }
}