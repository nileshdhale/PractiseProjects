package com.opencart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.libraries.BaseClass;

public class RegisterUserPage extends BaseClass{
	public RegisterUserPage() {
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txt_firstName;
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txt_LastName;
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_emailId;
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txt_Telephone;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txt_Confirmpassword;
	@FindBy(xpath="//input[@name='agree']")
	WebElement txt_checkbox;
	@FindBy(xpath="//input[@value='Continue']")
	WebElement txt_Continueclk;
	@FindBy(xpath="//a[normalize-space()='Continue']")
	WebElement txt_Continueclicklast;
	//a[normalize-space()='Continue']"
	
	public LoginPage RegisterUserAccount(String firstName,String lastName,String emailId,String telephone,String password,String cpassword) {
		txt_firstName.sendKeys(firstName);
		txt_LastName.sendKeys(lastName);
		txt_emailId.sendKeys(emailId);
		txt_Telephone.sendKeys(telephone);
		txt_password.sendKeys(password);
		txt_Confirmpassword.sendKeys(cpassword);
		txt_checkbox.click();
	     txt_Continueclk.click();
		return new LoginPage();
		
	}
		public void continueRegistration() {
			
			txt_Continueclicklast.click();
			
		}
		
		
		
	}
	


