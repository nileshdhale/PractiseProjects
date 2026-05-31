package com.opencart.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.opencart.libraries.BaseClass;
import com.opencart.pages.HomePageMain;
import com.opencart.pages.LoginPage;
import com.opencart.pages.SearchPage;

public class SearchProductTest extends BaseClass {
	
	LoginPage loginpage;
	SearchPage searchpage ;
	HomePageMain homepage; 
	
	public SearchProductTest() {
		
		super();
	}
	@BeforeMethod
	public  void setup() {
		initialization();
		 loginpage=new LoginPage();
		 searchpage  =new  SearchPage();
		 homepage=  new HomePageMain(); 
		 loginpage.LoginIntoOpenCart(prop.getProperty("username"), prop.getProperty("password"));
		  homepage.ClickOnSearch();
		}
	@Test
	public void searchPageTestCase1() {// SEARCH CRITERIA WITH DIFFRENT UNMATCHING OPTIONS
		searchpage.searchByCriteria();
	    String flag=   searchpage.verifyTextMessage();
		Assert.assertEquals(flag,"There is no product that matches the search criteria.");
		
	}
	@AfterMethod
	public  void teardown() {
		//driver.close();
		
		
		
		
	}

}
