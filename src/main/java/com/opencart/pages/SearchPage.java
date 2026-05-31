package com.opencart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.opencart.libraries.BaseClass;

public class SearchPage extends BaseClass {
	
	public SearchPage() {
		
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//input[@id='input-search']")
	WebElement txt_Keyword;
	@FindBy(xpath="//select[@name='category_id']")
	WebElement txt_CategoryDrp;
	@FindBy(xpath="//input[@name='sub_category']")
	WebElement txt_checkbox;
	@FindBy(xpath="//input[@id='button-search']")
	WebElement txt_searchbutton;
	@FindBy(xpath="//p[contains(text(),'There is no product that matches the search criter')]")
	WebElement txt_verifytext;
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement txt_Registeroption;
	
	public void searchByCriteria() {
		txt_Keyword.sendKeys("PC");
		//txt_CategoryDrp.click();
		Select select = new Select(txt_CategoryDrp);
		select.selectByVisibleText("Software");
		txt_checkbox.click();
		txt_searchbutton.click();
		
		
	}
	public String verifyTextMessage() {
		return txt_verifytext.getText();
		
		
		
		
	}
	
	
	
	
	


}
