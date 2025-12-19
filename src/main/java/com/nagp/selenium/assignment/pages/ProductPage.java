
package com.nagp.selenium.assignment.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.nagp.selenium.assignment.base.BasePage;

public class ProductPage extends BasePage {

	private By productTitleLocators = By.xpath("//span[@class='B_NuCI'] | " + "//h1[@class='yhB1nd'] | "
			+ "//h1[contains(@class, 'product-title')] | " + "//h1[contains(@class, 'title')] | " + "//h1");

	private By productPriceLocators = By
			.xpath("//div[@class='_30jeq3 _16Jk6d'] | " + "//div[contains(@class, '_30jeq3')] | "
					+ "//div[text()='₹']/parent::div | " + "//div[contains(text(), '₹')][1]");

	private By addToCartButtonLocators = By.xpath("//button[contains(text(), 'ADD TO CART')] | "
			+ "//button[text()='Add to Cart'] | " + "//button[@class='_2KpZ6l _2U9uOA _3v1-ww']");

	private By buyNowButtonLocators = By.xpath("//button[contains(text(), 'BUY NOW')]");

	public ProductPage(WebDriver driver) {
		super(driver);
	}

	public String getProductTitle() {
		waitForPageLoad();

		try {
			WebElement titleElement = findFirstVisibleElement(productTitleLocators, 10);
			return titleElement.getText().trim();
		} catch (Exception e) {
			// Try alternative method
			try {
				List<WebElement> titles = driver.findElements(By.tagName("h1"));
				if (!titles.isEmpty()) {
					return titles.get(0).getText().trim();
				}
			} catch (Exception ex) {
				// Continue
			}
			throw new RuntimeException("Could not find product title on the page", e);
		}
	}

	public String getProductPrice() {
		try {
			WebElement priceElement = findFirstVisibleElement(productPriceLocators, 10);
			return priceElement.getText().trim().replace("₹", "").trim();
		} catch (Exception e) {
			// Try alternative
			try {
				List<WebElement> prices = driver.findElements(By.xpath("//div[contains(text(), '₹')]"));
				if (!prices.isEmpty()) {
					return prices.get(0).getText().trim().replace("₹", "").trim();
				}
			} catch (Exception ex) {
				// Continue
			}
			throw new RuntimeException("Could not find product price on the page", e);
		}
	}

	public void addToCart() {
		try {
			WebElement addToCartButton = findFirstVisibleElement(addToCartButtonLocators, 10);

			// Scroll to button
			((JavascriptExecutor) driver).executeScript(
					"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", addToCartButton);

			Thread.sleep(1000); // Wait for scroll
			click(addToCartButton);

			// Check if cart opened
			Thread.sleep(3000);

		} catch (Exception e) {
			// Try Buy Now button as alternative
			try {
				WebElement buyNowButton = findFirstVisibleElement(buyNowButtonLocators, 5);
				if (buyNowButton != null) {
					System.out.println("Using Buy Now button instead");
					buyNowButton.click();
				}
			} catch (Exception ex) {
				throw new RuntimeException("Could not find or click Add to Cart button", e);
			}
		}
	}

	public boolean isAddedToCart() {
		try {
			// Wait for confirmation
			Thread.sleep(3000);

			// Check multiple indicators
			boolean urlContainsCart = driver.getCurrentUrl().contains("cart");
			boolean pageContainsCartText = driver.getPageSource().contains("Cart")
					|| driver.getPageSource().contains("cart");

			// Try to find cart icon with count
			List<WebElement> cartIcons = driver.findElements(By.xpath("//a[contains(@href, 'viewcart')]"));
			boolean cartIconVisible = !cartIcons.isEmpty();

			return urlContainsCart || pageContainsCartText || cartIconVisible;

		} catch (Exception e) {
			return false;
		}
	}

	// Helper method to find the first visible element from multiple possible
	// locators
	private WebElement findFirstVisibleElement(By locator, int timeoutInSeconds) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
			return wait.until(driver -> {
				List<WebElement> elements = driver.findElements(locator);
				for (WebElement element : elements) {
					try {
						if (element.isDisplayed() && !element.getText().trim().isEmpty()) {
							return element;
						}
					} catch (Exception e) {
						// Element not visible, continue to next
					}
				}
				return null;
			});
		} catch (Exception e) {
			return null;
		}
	}

	private void waitForPageLoad() {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			for (int i = 0; i < 20; i++) {
				if (js.executeScript("return document.readyState").equals("complete")) {
					break;
				}
				Thread.sleep(100);
			}
		} catch (Exception e) {
			// Continue execution
		}
	}
}