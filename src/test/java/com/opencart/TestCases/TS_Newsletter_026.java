package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.AffiliatePage;
import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyAccountPage;
import com.opencart.PageObjects.MyOrdersPage;
import com.opencart.PageObjects.NewsLetterSubScriptionPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_Newsletter_026 extends BaseClass {

	@Test
	public void NewsletterTest_001()  {
		NewsLetterSubScriptionPage NewsL= new NewsLetterSubScriptionPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		NewsL.setNewsLetterLink();
		}
	

	
	
	
	@Test
	public void NewsletterTest_002() {
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		HF.setNewsLetterCol();
		
		//setNewsLetterCol()
	}
	
	
	
	
	@Test
	public void NewsletterTest_003() {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setNewsLetterCol();
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
	}
	
	
	@Test
	public void NewsletterTest_004() {
		
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setFNewsLetter();
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		
	}
	
	
	
	
	@Test
	public void NewsletterTest_005() {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		HF.setFNewsLetter();
		
	}
	
	
	
	@Test
	public void NewsletterTest_006() {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setNewsLetterCol();
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		HF.setNewsLetterCol();
		NewsLetterSubScriptionPage NewsL=new NewsLetterSubScriptionPage(driver);
		NewsL.setNewsLetterBackBtn();
		
	}
	
	
	
	@Test
	public void NewsletterTest_007() {
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setNewsLetterCol();
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		HF.setNewsLetterCol();
		NewsLetterSubScriptionPage NewsL=new NewsLetterSubScriptionPage(driver);
	//	NewsL.setNewsLetterNO();
	//	NewsL.setNewsLetterYES();
		NewsL.setNewsLetterContinueBtn();
		HF.setNewsLetterCol();
		
		}
	
	
	
	@Test
	public void NewsletterTest_008() {
		NewsLetterSubScriptionPage NewsL=new NewsLetterSubScriptionPage(driver);
		RegistrationPage RP=new RegistrationPage(driver);
		RP.setMyAccount();
		RP.setRegiopt();
		RP.setRegfirstname("");
		RP.setReglastname("");
		RP.setRegemail("");
		RP.setRegTelephone("");
		RP.setRegpassword("");
		RP.setRegConfpassword("");
		RP.setNewsLetterYES();
	    RP.setRegsubmit();
		
	
	
	}
	
	
	
	@Test
	public void NewsletterTest_009() {
		
		NewsLetterSubScriptionPage NewsL=new NewsLetterSubScriptionPage(driver);
		RegistrationPage RP=new RegistrationPage(driver);
		RP.setMyAccount();
		RP.setRegiopt();
		RP.setRegfirstname("");
		RP.setReglastname("");
		RP.setRegemail("");
		RP.setRegTelephone("");
		RP.setRegpassword("");
		RP.setRegConfpassword("");
		RP.setNewsLetterNO();
	    RP.setRegsubmit();
	  //  NewsL.
	
	}
	
	
	
	@Test
	public void NewsletterTest_010() {
		
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setNewsLetterCol();
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		HF.setNewsLetterCol();
		
	}
	
	
	
	@Test
	public void NewsletterTest_011() {
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		HF.setNewsLetterCol();	
		
		
	}
	
	
	@Test
	public void NewsletterTest_012() {}
	
	
	
	
	
	
	@Test
	public void NewsletterTest_013() {}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
