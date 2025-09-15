package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.SearchPage;

public class SearchTest extends Base {
	
	SearchPage searchPage;
	HomePage homePage;
	
	public SearchTest()
	{
		super();
	}
	public WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver=initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		homePage=new HomePage(driver);
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	@Test(priority = 1)
	public void verifySearchWithValidProduct()
	{
		searchPage=homePage.searchForAProduct(dataProp.getProperty("validProduct"));
		
		//homePage.enterProductIntoSearchBoxField(dataProp.getProperty("validProduct"));
		//searchPage = homePage.clickOnSearchButton();
		
		//SearchPage searchPage=new SearchPage(driver);
		Assert.assertTrue(searchPage.displayStatusOfHpValidProduct());
	}

	@Test(priority = 2)
	public void verifySearchWithInValidProduct()
	{
		searchPage=homePage.searchForAProduct(dataProp.getProperty("invalidProduct"));
		
		//HomePage homePage=new HomePage(driver);
		//homePage.enterProductIntoSearchBoxField(dataProp.getProperty("invalidProduct"));
		//searchPage=homePage.clickOnSearchButton();
		
		//SearchPage searchPage=new SearchPage(driver);
		//String actualSearchMessage=searchPage.retrieveNoProductMessageText();//dataProp.getProperty("NoProductTextInSearchResults") abcd place pettu malli
		Assert.assertEquals(searchPage.retrieveNoProductMessageText(),"abcd","No Product in Search results is not displayed");
	}
	
	@Test(priority = 3,dependsOnMethods = {"verifySearchWithValidProduct","verifySearchWithInValidProduct"})
	public void verifySearchWithOutAnyProduct()
	{
		//HomePage homePage=new HomePage(driver);
		searchPage=homePage.clickOnSearchButton();
		
		
		//SearchPage searchPage=new SearchPage(driver);
		//String actualSearchMessage=searchPage.retrieveNoProductMessageText();
		Assert.assertEquals(searchPage.retrieveNoProductMessageText(), dataProp.getProperty("NoProductTextInSearchResults"),"No Product in Search results is not displayed");
	}
	
	
	
	
	
	
}
