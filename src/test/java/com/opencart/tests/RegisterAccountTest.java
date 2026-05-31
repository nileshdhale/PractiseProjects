package com.opencart.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.opencart.libraries.BaseClass;
import com.opencart.libraries.ExcelUtils;
import com.opencart.pages.LoginPage;
import com.opencart.pages.RegisterUserPage;


public class RegisterAccountTest extends BaseClass {
	LoginPage loginpage;
	RegisterUserPage registerpage;
	ExcelUtils utils;
	String sheetName="registerdata";
	
	public RegisterAccountTest() {
		
		super();
	}
	@BeforeMethod
	public void setup() {
		initialization();
	    loginpage= new LoginPage();
	    registerpage=new RegisterUserPage();
	     utils= new ExcelUtils();
	     loginpage.SelectRegisterOption();
	    
	}
	@DataProvider
	public Object[][] getTestData(){
		Object data[][]= ExcelUtils.getTestData(sheetName);
		return data;
	}
	
	
	
	
	@Test(dataProvider="getTestData")
	public void RegisterUserTestCase(String firstName,String lastName,String emailId,String telephone,String password,String cpassword) {
		registerpage.RegisterUserAccount(firstName,lastName,emailId,telephone,password,cpassword);
		registerpage.continueRegistration();
		
	}@AfterMethod
	public void teardown() {
		//driver.close();
		
	}

}
