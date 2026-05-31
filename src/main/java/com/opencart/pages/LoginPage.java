package com.opencart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.libraries.BaseClass;

public class LoginPage extends BaseClass {
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement txt_Myaccount;
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
	WebElement txt_Loginoption;
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_emailId;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	@FindBy(xpath="//input[@value='Login']")
	WebElement txt_Loginbutton;
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement txt_Registeroption;
	
	public String VerifyTitleOfPage() {
		
		 return driver.getTitle();
		
	}
	
	
	public HomePageMain LoginIntoOpenCart(String username,String password) {
		//txt_emailId.clear();
		txt_Myaccount.click();
		txt_Loginoption.click();
		txt_emailId.sendKeys(username);
		//txt_password.clear();
		txt_password.sendKeys(password);
		txt_Loginbutton.click();
		return new HomePageMain();
		
	}
	
	public void SelectRegisterOption() {
		txt_Myaccount.click();
		txt_Registeroption.click();
		
	}
	
	
	

}
