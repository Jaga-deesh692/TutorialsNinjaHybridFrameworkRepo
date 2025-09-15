package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountSuccessPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.utils.Utilities;

public class RegisterTest extends Base {
	
	RegisterPage registerPage;
	AccountSuccessPage accountSuccessPage;
	
	public RegisterTest()
	{
		super();
	}
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver=initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		HomePage homePage=new HomePage(driver);
		//homePage.clickOnMyAccount();
		//registerPage=homePage.selectRegisterOption();
		registerPage=homePage.navigateToRegisterPage();
		
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	@Test(priority = 1)
	public void verifyRegisteringAnAccountWithMandatoryFields()
	{

		accountSuccessPage=registerPage.registerWithMandatoryFields(dataProp.getProperty("firstName"), dataProp.getProperty("lastName"), Utilities.generateEmailWithTimeStamp(), dataProp.getProperty("telephoneNumber"), prop.getProperty("validPassword"));

//		registerPage.enterFirstName(dataProp.getProperty("firstName"));
//		registerPage.enterLastName(dataProp.getProperty("lastName"));
//		registerPage.enterEmailAddress(Utilities.generateEmailWithTimeStamp());
//		registerPage.enterTelephoneNumber(dataProp.getProperty("telephoneNumber"));
//		registerPage.enterPassword(prop.getProperty("validPassword"));
//		registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
//		registerPage.selectPrivacyPolicy();
//		accountSuccessPage = registerPage.clickOnContinueButton();
		
		
		//AccountSuccessPage accountSuccessPage=new AccountSuccessPage(driver);
		//String actualSuccessHeading=accountSuccessPage.retrieveAccountSuccessPageHeading();
		
		Assert.assertEquals(accountSuccessPage.retrieveAccountSuccessPageHeading(), dataProp.getProperty("accountSuccessfullyCreatedHeading"),"Account Success Page is not Displayed");	
	
		
	}
	
	@Test(priority = 2)
	public void verifyRegisteringAccountByProvidingAllFields()
	{
		accountSuccessPage=registerPage.registerWithMandatoryAllFields(dataProp.getProperty("firstName"), dataProp.getProperty("lastName"), Utilities.generateEmailWithTimeStamp(), dataProp.getProperty("telephoneNumber"), prop.getProperty("validPassword"));
		
//		registerPage.enterFirstName(dataProp.getProperty("firstName"));
//		registerPage.enterLastName(dataProp.getProperty("lastName"));
//		registerPage.enterEmailAddress(Utilities.generateEmailWithTimeStamp());
//		registerPage.enterTelephoneNumber(dataProp.getProperty("telephoneNumber"));
//		registerPage.enterPassword(prop.getProperty("validPassword"));
//		registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
//		registerPage.yesNewsletterOption();
//		registerPage.selectPrivacyPolicy();
		//registerPage.clickOnContinueButton();
		//accountSuccessPage = registerPage.clickOnContinueButton();
		//AccountSuccessPage accountSuccessPage=new AccountSuccessPage(driver);
		//String actualSuccessHeading=accountSuccessPage.retrieveAccountSuccessPageHeading();
		Assert.assertEquals(accountSuccessPage.retrieveAccountSuccessPageHeading(), dataProp.getProperty("accountSuccessfullyCreatedHeading"),"Account Success Page is not Displayed");	
	
		
	}
	
	@Test(priority = 3)
	public void verifyRegisteringAccountWithExistingEmailAddress()
	{
		registerPage.registerWithMandatoryAllFields(dataProp.getProperty("firstName"), dataProp.getProperty("lastName"), prop.getProperty("validEmail"), dataProp.getProperty("telephoneNumber"), prop.getProperty("validPassword"));
		
		
//		registerPage.enterFirstName(dataProp.getProperty("firstName"));
//		registerPage.enterLastName(dataProp.getProperty("lastName"));
//		registerPage.enterEmailAddress(prop.getProperty("validEmail"));
//		registerPage.enterTelephoneNumber(dataProp.getProperty("telephoneNumber"));
//		registerPage.enterPassword(prop.getProperty("validPassword"));
//		registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
//		registerPage.yesNewsletterOption();
//		registerPage.selectPrivacyPolicy();
//		registerPage.clickOnContinueButton();
		
		
		//String ActualWarning=registerPage.retrieveDuplicateEmailAddressWarning();
		Assert.assertTrue(registerPage.retrieveDuplicateEmailAddressWarning().contains(dataProp.getProperty("duplicateEmailWarning")),"Warning Message regarding duplicate email address is not displayed");
		
	}
	
	@Test(priority = 4)
	public void verifyRegisteringAccountWithoutFillingAnyDetails()
	{
		
		
		registerPage.clickOnContinueButton();
	    Assert.assertTrue(registerPage.displayStatusOfWarningMessages(dataProp.getProperty("privacyPolicyWarning"), dataProp.getProperty("firstNameWarning"), dataProp.getProperty("lastNameWarning"), dataProp.getProperty("emailWarning"), dataProp.getProperty("telephoneWarning"), dataProp.getProperty("passwordWarning")));
		
		//String actualPrivacyPolicyWarning=registerPage.retrievePrivacyPolicyWarning();
		//Assert.assertTrue(registerPage.retrievePrivacyPolicyWarning().contains(dataProp.getProperty("privacyPolicyWarning")), "Privacy Policy message is Not Displayed");
		
		//String actualFirstNameWarning=registerPage.retrieveFirstNameWarning();
		//Assert.assertEquals(registerPage.retrieveFirstNameWarning(), dataProp.getProperty("firstNameWarning"),"First name Warning message is Not Displayed");
		
		//String actualLastNameWarning=registerPage.retrieveLastNameWarning();
		//Assert.assertEquals(registerPage.retrieveLastNameWarning(), dataProp.getProperty("lastNameWarning"),"Last name Warning message is Not Displayed");
		
		//String actualEmailWarning=registerPage.retrieveEmailWarning();
		//Assert.assertEquals(registerPage.retrieveEmailWarning(), dataProp.getProperty("emailWarning"),"Email Warning message is Not Displayed");
		
		//String actualTelephoneWarning=registerPage.retrieveTelephoneWarning();
		//Assert.assertEquals(registerPage.retrieveTelephoneWarning(),dataProp.getProperty("telephoneWarning"),"Telephone Warning message is Not Displayed");
		
		//String actualPasswordWarning=registerPage.retrievePasswordWarning();
		//Assert.assertEquals(registerPage.retrievePasswordWarning(), dataProp.getProperty("passwordWarning"),"Password Warning message is Not Displayed");
	
		
	}

}
