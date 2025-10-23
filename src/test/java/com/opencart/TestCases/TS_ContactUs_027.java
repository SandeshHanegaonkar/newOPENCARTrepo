package com.opencart.TestCases;

import com.opencart.PageObjects.AddToCartPage;
import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.RegistrationPage;
import com.opencart.PageObjects.ContactUsPage;
import com.opencart.PageObjects.ShoppingCartPage;

public class TS_ContactUs_027 extends BaseClass {

	
	
	
	
	
	public void ContactUsTest_001() {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		
		
	}
	
	

	
	public void ContactUsTest_002() {
		
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setFContactUs();
		
		
	}
	
	
	
	public void ContactUsTest_003() throws InterruptedException {
		
		AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
	    ShoppingCartPage SC=new ShoppingCartPage(driver);
		LP.setSearchBox("iMac");
		LP.setSearchBtn();
		Thread.sleep(3000);
		ATC.setAddToCartDirect();
		SC.setShoppingCart_Link_Direct();
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		RegistrationPage RP=new RegistrationPage(driver);
		HF.setCheckout();
		
	}
	
	
	
	
	
	public void ContactUsTest_004() {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page
		
	
		//Validate ContactUs Page
		
		
		
	}
	
	
	
	public void ContactUsTest_005() {
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page
		
	}
	
	
	
	
	
	
	public void ContactUsTest_006() {
		ContactUsPage Con =new ContactUsPage(driver);
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page	
		Con.setYourName_ContactUs();
		Con.setEmail_ContactUs();
		Con.setEnquiry_ContactUs();
		Con.setcontinueBtn_ContactUs();
		
	}
	
	
	
	public void ContactUsTest_007() {
		ContactUsPage Con =new ContactUsPage(driver);
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page
		Con.setcontinueBtn_ContactUs();
		
		
	}
	
	
	
	public void ContactUsTest_008() {
		ContactUsPage Con =new ContactUsPage(driver);
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page
		 Con.setYourName_ContactUs();
		 Con.setEnquiry_ContactUs();
		 Con.setEmail_ContactUs();
		Con.setcontinueBtn_ContactUs();
		
	}
	
	
	
	public void ContactUsTest_009() {
		ContactUsPage Con =new ContactUsPage(driver);
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page
		Con.setEnquiry_ContactUs();
		Con.setcontinueBtn_ContactUs();
		
	}
	
	
	
	public void ContactUsTest_010() {
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page
		
		
	}
	
	
	public void ContactUsTest_011() {
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setPhoneIconContactUs();
		//Validate ContactUs Page
	}
	
	
	
	
	public void ContactUsTest_012() {
		
		
		
	}
	
	
	
public void ContactUsTest_013() {
		
		
		
	}
	
	
}
