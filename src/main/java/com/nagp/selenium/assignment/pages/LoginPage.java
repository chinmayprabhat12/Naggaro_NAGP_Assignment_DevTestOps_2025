////package com.nagp.selenium.assignment.pages;
////
////import org.openqa.selenium.WebDriver;
////import org.openqa.selenium.WebElement;
////import org.openqa.selenium.support.FindBy;
////
////import com.nagp.selenium.assignment.base.BasePage;
////
////public class LoginPage extends BasePage {
////
////	@FindBy(xpath = "//*[@id=\"container\"]/div/div[3]/div/div[2]/div/form/div[1]/input")
////	private WebElement emailInput;
////
////	@FindBy(xpath = "//*[@id=\"container\"]/div/div[3]/div/div[2]/div/form/div[3]/button")
////	private WebElement requestOtpButton;
////
////	@FindBy(xpath = "//*[@id=\"container\"]/div/div[3]/div/div[2]/div/div/form/div")
////	private WebElement passwordInput;
////
////	@FindBy(id = "signInSubmit")
////	private WebElement signInSubmitButton;
////
////	@FindBy(className = "a-alert-content")
////	private WebElement errorMessage;
////
////	@FindBy(xpath = "//*[@id=\"container\"]/div/div[3]/div/div[2]/div/form/div[1]/span[2]")
////	private WebElement requiredErrorMessage;
////
////	@FindBy(css = "form[action*='verify'] input[type='text'], #auth-captcha-image, .a-box.a-alert-inline")
////	private WebElement captchaElement;
////
////	public LoginPage(WebDriver driver) {
////		super(driver);
////	}
////
////	public void enterEmail(String email) {
////		type(emailInput, email);
////		click(requestOtpButton);
////	}
////
////	public void enterPassword(String password) {
////		type(passwordInput, password);
////		click(signInSubmitButton);
////	}
////
////	public String getErrorMessage() {
////		waitForElement(errorMessage);
////		return getText(errorMessage);
////	}
////
////	public String getRequiredErrorMessage() {
////		waitForElement(requiredErrorMessage);
////		return getText(requiredErrorMessage);
////	}
////
////	public boolean isCaptchaPresent() {
////		try {
////			return captchaElement.isDisplayed() || driver.getPageSource().contains("captcha")
////					|| driver.getPageSource().contains("puzzle") || driver.getPageSource().contains("verify");
////		} catch (Exception e) {
////			return false;
////		}
////	}
////}
//
//package com.nagp.selenium.assignment.pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//
//import com.nagp.selenium.assignment.base.BasePage;
//
//public class LoginPage extends BasePage {
//
//	// Flipkart login modal elements
//	@FindBy(xpath = "//input[@type='text' and (@class='_2IX_2- VJZDxU' or contains(@class, '_2IX_2-'))]")
//	private WebElement emailInput;
//
//	@FindBy(xpath = "//input[@type='password' and (@class='_2IX_2- _3mctLh VJZDxU' or contains(@class, '_2IX_2-'))]")
//	private WebElement passwordInput;
//
//	@FindBy(xpath = "//button[@type='submit' and (@class='_2KpZ6l _2HKlqd _3AWRsL' or contains(text(), 'Login'))]")
//	private WebElement loginButton;
//
//	@FindBy(xpath = "//button[contains(text(), 'Request OTP')]")
//	private WebElement requestOtpButton;
//
//	@FindBy(xpath = "//span[contains(text(), 'Please enter valid Email ID/Mobile number')]")
//	private WebElement errorMessage;
//
//	@FindBy(xpath = "//span[@class='_2YULOR' or contains(text(), 'Enter Email/Mobile number')]")
//	private WebElement requiredErrorMessage;
//
//	@FindBy(xpath = "//span[text()='Your username or password is incorrect']")
//	private WebElement incorrectPasswordError;
//
//	public LoginPage(WebDriver driver) {
//		super(driver);
//	}
//
//	public void enterEmail(String email) {
//		wait.until(ExpectedConditions.visibilityOf(emailInput));
//		type(emailInput, email);
//	}
//
//	public void enterPassword(String password) {
//		wait.until(ExpectedConditions.visibilityOf(passwordInput));
//		type(passwordInput, password);
//	}
//
//	public void clickLogin() {
//		click(loginButton);
//	}
//
//	public void clickRequestOtp() {
//		click(requestOtpButton);
//	}
//
//	public String getErrorMessage() {
//		try {
//			wait.until(ExpectedConditions.visibilityOf(errorMessage));
//			return getText(errorMessage);
//		} catch (Exception e) {
//			try {
//				wait.until(ExpectedConditions.visibilityOf(incorrectPasswordError));
//				return getText(incorrectPasswordError);
//			} catch (Exception ex) {
//				return "No error message found";
//			}
//		}
//	}
//
//	public String getRequiredErrorMessage() {
//		try {
//			wait.until(ExpectedConditions.visibilityOf(requiredErrorMessage));
//			return getText(requiredErrorMessage);
//		} catch (Exception e) {
//			return "No required error message found";
//		}
//	}
//
//	public boolean isCaptchaPresent() {
//		try {
//			Thread.sleep(1000);
//			return driver.getPageSource().contains("captcha") || driver.getPageSource().contains("puzzle")
//					|| driver.getPageSource().contains("verify")
//					|| driver.findElements(By.xpath("//img[contains(@src, 'captcha')]")).size() > 0;
//		} catch (Exception e) {
//			return false;
//		}
//	}
//}