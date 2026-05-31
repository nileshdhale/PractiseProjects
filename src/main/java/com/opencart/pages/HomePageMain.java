package com.opencart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.libraries.BaseClass;

public class HomePageMain extends BaseClass  {
	public HomePageMain() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//i[@class='fa fa-search']")
	WebElement txt_ClkSearch;
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement txt_;
	
	public void ClickOnSearch() {
		txt_ClkSearch.click();

}
}