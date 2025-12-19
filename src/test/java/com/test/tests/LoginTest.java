////package com.test.tests;
////
////import org.testng.Assert;
////import org.testng.annotations.Test;
////
////import com.nagp.selenium.assignment.base.BaseTest;
////import com.nagp.selenium.assignment.excel.ExcelDataProvider;
////import com.nagp.selenium.assignment.pages.HomePage;
////import com.nagp.selenium.assignment.pages.LoginPage;
////
////public class LoginTest extends BaseTest {
////
////	@Test(priority = 1)
////	public void testEmptyEmailLogin() {
////		HomePage homePage = new HomePage(driver);
////		LoginPage loginPage = new LoginPage(driver);
////
////		homePage.navigateToHomePage();
////		homePage.clickSignIn();
////
////		loginPage.enterEmail("");
////
////		Assert.assertTrue(loginPage.getRequiredErrorMessage().contains("Enter your mobile number or email1"));
////	}
////
////	@Test(priority = 2, dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class)
////	public void testInvalidLogin(String email, String password) {
////		HomePage homePage = new HomePage(driver);
////		LoginPage loginPage = new LoginPage(driver);
////
////		homePage.navigateToHomePage();
////		homePage.clickSignIn();
////
////		loginPage.enterEmail(email);
////		loginPage.enterPassword(password);
////
////		if (loginPage.isCaptchaPresent()) {
////			System.out.println("CAPTCHA detected, skipping test");
////			return;
////		}
////
////		String errorMessage = loginPage.getErrorMessage();
////		Assert.assertTrue(
////				errorMessage.toLowerCase().contains("incorrect") || errorMessage.toLowerCase().contains("problem"),
////				"Expected error message not found. Actual: " + errorMessage);
////	}
////}
//
//package com.test.tests;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import com.nagp.selenium.assignment.base.BaseTest;
//import com.nagp.selenium.assignment.excel.ExcelDataProvider;
//import com.nagp.selenium.assignment.pages.HomePage;
//import com.nagp.selenium.assignment.pages.LoginPage;
//
//public class LoginTest extends BaseTest {
//
//	@Test(priority = 1)
//	public void testEmptyEmailLogin() {
//		HomePage homePage = new HomePage(driver);
//		LoginPage loginPage = new LoginPage(driver);
//
//		homePage.navigateToHomePage();
//		homePage.clickSignIn();
//
//		// Wait for login modal to appear
//		try {
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//
//		// Click login button without entering email
//		loginPage.clickLogin();
//
//		// Wait for error message
//		try {
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//
//		String errorMessage = loginPage.getRequiredErrorMessage();
//		System.out.println("Error message: " + errorMessage);
//		Assert.assertTrue(errorMessage.contains("Enter Email") || errorMessage.contains("Please enter")
//				|| errorMessage.contains("valid"), "Expected error message not found. Actual: " + errorMessage);
//	}
//
//	@Test(priority = 2, dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class)
//	public void testInvalidLogin(String email, String password) {
//		HomePage homePage = new HomePage(driver);
//		LoginPage loginPage = new LoginPage(driver);
//
//		homePage.navigateToHomePage();
//		homePage.clickSignIn();
//
//		// Wait for login modal
//		try {
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//
//		// Enter credentials
//		loginPage.enterEmail(email);
//		loginPage.enterPassword(password);
//		loginPage.clickLogin();
//
//		if (loginPage.isCaptchaPresent()) {
//			System.out.println("CAPTCHA detected, skipping test");
//			return;
//		}
//
//		// Wait for error message
//		try {
//			Thread.sleep(3000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//
//		String errorMessage = loginPage.getErrorMessage();
//		System.out.println("Login error: " + errorMessage);
//		Assert.assertTrue(
//				errorMessage.toLowerCase().contains("incorrect") || errorMessage.toLowerCase().contains("valid")
//						|| errorMessage.toLowerCase().contains("error") || errorMessage.contains("Please enter"),
//				"Expected error message not found. Actual: " + errorMessage);
//	}
//}
