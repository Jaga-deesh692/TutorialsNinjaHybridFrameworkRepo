package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	WebDriver driver;
	public RegisterPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="input-firstname")
	private WebElement firstNameField;
	
	@FindBy(id="input-lastname")
	private WebElement lastNameField;
	
	@FindBy(name="email")
	private WebElement emailAddressField;
	
	@FindBy(name="telephone")
	private WebElement telephoneField;
	
	@FindBy(id="input-password")
	private WebElement passwordField;
	
	@FindBy(id="input-confirm")
	private WebElement passwordConfirmedField;
	
	@FindBy(name="agree")
	private WebElement privacyPolicyField;
	
	@FindBy(xpath="//input[@class='btn btn-primary']")
	private WebElement continueButton;
	
	@FindBy(xpath="//input[@name='newsletter'][1]")
	private WebElement yesNewsletterOption;
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")
	private WebElement duplicateEmailAddressWarning;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement privacyPolicyWarning;
	
	@FindBy(xpath="//input[@id='input-firstname']/following-sibling::div")
	private WebElement firstNameWarning;
	
	@FindBy(xpath="//input[@id='input-lastname']/following-sibling::div")
	WebElement lastNameWarning;
	
	@FindBy(xpath="//input[@id='input-email']/following-sibling::div")
	WebElement emailWarning;
	
	@FindBy(xpath="//input[@id='input-telephone']/following-sibling::div")
	private WebElement telephoneWarning;
	
	@FindBy(xpath="//input[@id='input-password']/following-sibling::div")
	private WebElement passwordWarning;
	
	//Actions
	
	public String retrievePasswordWarning()
	{
		String passwordWarningText=passwordWarning.getText();
		return passwordWarningText;
	}
	
	public String retrieveTelephoneWarning()
	{
		String telephoneWarningText=telephoneWarning.getText();
		return telephoneWarningText;
	}
	
	public String retrieveEmailWarning()
	{
		String emailWarningText=emailWarning.getText();
		return emailWarningText;
	}
	
	public String retrieveLastNameWarning()
	{
		String lastNameWarningText=lastNameWarning.getText();
		return lastNameWarningText;
	}
	
	public String retrieveFirstNameWarning()
	{
		String firstNameWarningText=firstNameWarning.getText();
		return firstNameWarningText;
	}
	
	public String retrievePrivacyPolicyWarning()
	{
		String privacyPolicyWarningText=privacyPolicyWarning.getText();
		return privacyPolicyWarningText;
	}
	
	public void enterFirstName(String firstNametext)
	{
		firstNameField.sendKeys(firstNametext);
	}
	
	public void enterLastName(String lastNameText)
	{
		lastNameField.sendKeys(lastNameText);
	}
	
	public void enterEmailAddress(String emailText)
	{
		emailAddressField.sendKeys(emailText);
	}
	
	public void enterTelephoneNumber(String TelephoneText)
	{
		telephoneField.sendKeys(TelephoneText);
	}
	
	public void enterPassword(String passwordText)
	{
		passwordField.sendKeys(passwordText);
	}
	
	public void enterConfirmPassword(String passwordText)
	{
		passwordConfirmedField.sendKeys(passwordText);
	}
	
	public void selectPrivacyPolicy()
	{
		privacyPolicyField.click();
	}
	
	public AccountSuccessPage clickOnContinueButton()
	{
		continueButton.click();
		return new AccountSuccessPage(driver);
	}
	
	public void yesNewsletterOption()
	{
		yesNewsletterOption.click();
	}
	
	public String retrieveDuplicateEmailAddressWarning()
	{
		String duplicateEmailWarningText=duplicateEmailAddressWarning.getText();
		return duplicateEmailWarningText;
	}
	
	//combined all mandatory fields
	
	public AccountSuccessPage registerWithMandatoryFields(String firstNametext,String lastNameText,String emailText,String TelephoneText,String passwordText)
	{
		firstNameField.sendKeys(firstNametext);
		lastNameField.sendKeys(lastNameText);
		emailAddressField.sendKeys(emailText);
		telephoneField.sendKeys(TelephoneText);
		passwordField.sendKeys(passwordText);
		passwordConfirmedField.sendKeys(passwordText);
		privacyPolicyField.click();
		continueButton.click();
		return new AccountSuccessPage(driver);
	
	}
		
	public AccountSuccessPage registerWithMandatoryAllFields(String firstNametext,String lastNameText,String emailText,String TelephoneText,String passwordText)
	{
		firstNameField.sendKeys(firstNametext);
		lastNameField.sendKeys(lastNameText);
		emailAddressField.sendKeys(emailText);
		telephoneField.sendKeys(TelephoneText);
		passwordField.sendKeys(passwordText);
		passwordConfirmedField.sendKeys(passwordText);
		yesNewsletterOption.click();
		privacyPolicyField.click();
		continueButton.click();
		return new AccountSuccessPage(driver);
	
	}
	
	public boolean displayStatusOfWarningMessages(String exceptedPrivacyPolicyWarning,String exceptedFirstNameWarning,String exceptedLastNameWarning,String exceptedEmailWarning,String exceptedTelephoneWarning,String exceptedPasswordWarning)
	{
		
		//String actualprivacyPolicyWarningText=privacyPolicyWarning.getText();
		//String actualFirstNameWarningText=firstNameWarning.getText();
		//String actualLastNameWarningText=lastNameWarning.getText();
		//String actualEmailWarningText=emailWarning.getText();
		//String actualTelephoneWarningText=telephoneWarning.getText();
		//String actualPasswordWarningText=passwordWarning.getText();
		
		boolean privacyPolicyWarningStatus=privacyPolicyWarning.getText().contains(exceptedPrivacyPolicyWarning);
		boolean firstNameWarningStatus=firstNameWarning.getText().equals(exceptedFirstNameWarning);
		boolean lastNameWarningStatus=lastNameWarning.getText().equals(exceptedLastNameWarning);
		boolean emailWarningStatus=emailWarning.getText().equals(exceptedEmailWarning);
		boolean telephoneWarningStatus=telephoneWarning.getText().equals(exceptedTelephoneWarning);
		boolean passwordWarningStatus=passwordWarning.getText().equals(exceptedPasswordWarning);
		return privacyPolicyWarningStatus && firstNameWarningStatus && lastNameWarningStatus && emailWarningStatus && telephoneWarningStatus && passwordWarningStatus;
		
		
		
	}
	
	
	
	
	
	

}
