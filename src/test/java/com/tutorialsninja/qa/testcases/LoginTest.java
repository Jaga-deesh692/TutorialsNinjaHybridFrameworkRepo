package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;

public class LoginTest extends Base {
	
	LoginPage loginPage;
	
	public LoginTest() {
		super();       //idhi parent class constructor ni call chesthundhi parent class vachi base
	}
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver=initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		
		HomePage homePage=new HomePage(driver);
//		homePage.clickOnMyAccount();
//	    loginPage = homePage.selectLoginOption(); ikkada redu lines rasebadhulu kinda oka line loo ne rasesam.
		loginPage=homePage.navigateToLoginPage();
		
		}
	
	@AfterMethod
	public void teardown()
	{
		driver.close();
	}
	
	@Test(priority = 1,dataProvider ="validCredentialsSupplier" )
	public void verifyLoginWithValidCredentials(String email,String password)
	{
		
		
//		loginPage.enterEmailAddress(email);
//		loginPage.enterPassword(password);
//		AccountPage accountPage=loginPage.clickOnLoginButton();
		AccountPage accountPage=loginPage.login(email, password);
		
		Assert.assertTrue(accountPage.getDisplayStatusOfEditYourAccountInformationOption(),"Edit Your Account Information option is not displayed");
		
		
	}
	
	@DataProvider(name="validCredentialsSupplier")
	public Object[][] supplyTestData()
	{
		Object[][] data= Utilities.getTestDataFromExcel("Login");
		
		return data;
	}
	
	@Test(priority = 2)
	public void verifyLoginWithInValidCredentials()
	{
		
//		loginPage.enterEmailAddress(Utilities.generateEmailWithTimeStamp());
//		loginPage.enterPassword(dataProp.getProperty("invalidpassword"));
//		loginPage.clickOnLoginButton();
		loginPage.login(Utilities.generateEmailWithTimeStamp(), dataProp.getProperty("invalidpassword"));
		
		
		//String actualWarningMessage=loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
		//String exceptedWarningMessage=dataProp.getProperty("emailPasswordNoMatchWarning");
		Assert.assertTrue(loginPage.retriveEmailPasswordNotMatchingWarningMessageText().contains(dataProp.getProperty("emailPasswordNoMatchWarning")), "excepted Warning Message is not displayed");
			
	}
	
	@Test(priority = 3)
	public void verifyLoginWithInValidEmailAndValidPassword()
	{
		
//		loginPage.enterEmailAddress(Utilities.generateEmailWithTimeStamp());
//		loginPage.enterPassword(prop.getProperty("validPassword"));
//		loginPage.clickOnLoginButton();
		loginPage.login(Utilities.generateEmailWithTimeStamp(), prop.getProperty("validPassword"));
	
//		String actualWarningMessage=loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
//		String exceptedWarningMessage=dataProp.getProperty("emailPasswordNoMatchWarning");
//		Assert.assertTrue(actualWarningMessage.contains(exceptedWarningMessage), "excepted Warning Message is not displayed");
		Assert.assertTrue(loginPage.retriveEmailPasswordNotMatchingWarningMessageText().contains(dataProp.getProperty("emailPasswordNoMatchWarning")), "excepted Warning Message is not displayed");
		
			
	}
	
	@Test(priority=4)
	public void verifyLoginWithValidEmailAndInValidPassword()
	{
		
//		loginPage.enterEmailAddress(prop.getProperty("validEmail"));
//		loginPage.enterPassword(dataProp.getProperty("invalidpassword"));
//		loginPage.clickOnLoginButton();
		
		loginPage.login(prop.getProperty("validEmail"), dataProp.getProperty("invalidpassword"));
		
		
//		String actualWarningMessage=loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
//		String exceptedWarningMessage=dataProp.getProperty("emailPasswordNoMatchWarning");
//		Assert.assertTrue(actualWarningMessage.contains(exceptedWarningMessage), "excepted Warning Message is not displayed");
		Assert.assertTrue(loginPage.retriveEmailPasswordNotMatchingWarningMessageText().contains(dataProp.getProperty("emailPasswordNoMatchWarning")), "excepted Warning Message is not displayed");
			
	}
	
	@Test(priority = 5)
	public void verifyLoginWithOutProvidingCredentials()
	{
		
		loginPage.clickOnLoginButton();
		
//		String actualWarningMessage=loginPage.retriveEmailPasswordNotMatchingWarningMessageText();
//		String exceptedWarningMessage=dataProp.getProperty("emailPasswordNoMatchWarning");
//		Assert.assertTrue(actualWarningMessage.contains(exceptedWarningMessage), "excepted Warning Message is not displayed");
		Assert.assertTrue(loginPage.retriveEmailPasswordNotMatchingWarningMessageText().contains(dataProp.getProperty("emailPasswordNoMatchWarning")), "excepted Warning Message is not displayed");
			
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
