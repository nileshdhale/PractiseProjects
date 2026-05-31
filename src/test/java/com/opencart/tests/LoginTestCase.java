package com.opencart.tests;





import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.opencart.libraries.BaseClass;

import com.opencart.pages.LoginPage;

public class LoginTestCase extends  BaseClass{
	
	LoginPage loginpage;
	
	
   public LoginTestCase() {
		
		super();
		
	}
	@BeforeMethod
	public void  setup() {
		initialization();
	    loginpage= new LoginPage();
	}@Test(priority=1)
	public void Login() throws InterruptedException {
		
		loginpage.LoginIntoOpenCart(prop.getProperty("username"), prop.getProperty("password"));
		String flag=loginpage.VerifyTitleOfPage();
		Assert.assertEquals(flag,"My Account");
		Reporter.log("Login test passed");
	}

	@AfterMethod
   public void TearDown() {
	   
	  driver.quit();
   }
}
