package com.opencart.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

public class MyAccountPage extends BaseClass{

	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[1]/li[1]/a[1]")
	WebElement EditAccountInfoLink;
	
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[1]/li[2]/a[1]")
	WebElement ChangeYrPassword;
	
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[1]/li[3]/a[1]")
	WebElement ModifyYrAdrrBookEntry;
	
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[1]/li[4]/a[1]")
	WebElement ModifyYrWishList;
	                                   
	
	
	@FindBy(xpath="/html/body/div[2]/div/aside/div/a[12]")
	WebElement TransactionsCol;
	
	public void setTransactionsCol() {TransactionsCol.click();}
	
	
	
	public MyAccountPage(WebDriver rdriver) {
		driver=rdriver;
	      PageFactory.initElements(rdriver,this);
	}


	public void setChangeYrPassword() {ChangeYrPassword.click();}
	
	
	public void setEditAccountInfoLink() {EditAccountInfoLink.click();}
	
	
	public void setModifyYrAdrrBookEntry() {ModifyYrAdrrBookEntry.click();}
	
	
	public void setModifyYrWishList() {ModifyYrWishList.click();}
	
	
}
