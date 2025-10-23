package com.opencart.TestCases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_LoginTestCases_002 extends BaseClass {
	

	 @Test
	 public  void LoginnTest01() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire123@gmail.com");
		 LG.setLogEpassword("hingmire");
		 LG.setLoginButton();
		 
	 }
	 
	 
	 
	 @Test
	 public  void LoginnTest02() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire123@gmail.com");
		 LG.setLogEpassword("hinggmiree");
		 LG.setLoginButton(); 
		 
		 
		 
		 
	 }
	 
	 
	 
	 

	 
	 @Test
	 public  void LoginnTest03() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire1234@gmail.com");
		 LG.setLogEpassword("hingmire");
		 LG.setLoginButton();
		 
		 
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest04() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire123@gmail.com");
		 LG.setLogEpassword("hingmiree");
		 LG.setLoginButton(); 
		 
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest05() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("hingmire");
		 LG.setLogEpassword("prishahingmire123@gmail.com");
		 LG.setLoginButton(); 
		 
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest06() throws IOException, InterruptedException {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		LG.setLogForgotpassword();
		 
		 
		 
		 
	 }
	 
	/* 
	 @Test
	 public  void LoginnTest07() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
		 
		 
		 
	 }  */
	 
	 
	 @Test
	 public  void LoginnTest08() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 
		 LG.setMyAccount();
		 LG.setLoginopt();
		
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest09() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire123@gmail.com");
		 LG.setLogEpassword("hinmire");
		 LG.setLoginButton();
		 
	 }
	 
	 @Test
	 public  void LoginnTest10() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton(); 
		 LG.setLogOutDropDown(); 
		 
		 
	 }
	 
	 @Test
	 public  void LoginnTest11() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire123@gmail.com");
		 LG.setLogEpassword("hinmire");
		 LG.setLoginButton();
		 
	 }
	 
	 
	 
	 @Test
	 public  void LoginnTest12() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire123@gmail.com");
		 LG.setLogEpassword("hinmiree");
		 LG.setLoginButton(); 
		 
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest13() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		// LG.setLogEadress("");
		 LG.setLogEpassword("");
		// LG.setLoginButton();	 
		 
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest14() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();	 
		 
		 
		 
		 
	 }
	 
	 
	
	 
	 
	 @Test
	 public  void LoginnTest15() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();	 
		 
		 
		 
		 
	 }


	 @Test
	 public  void LoginnTest16() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
		 
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();	 
		 
		 LG.setChangepassword();
		 LG.setNewPassword();
		 LG.setConfNewPassword();
		 LG.setNewPasswordContiueBtn();
		 
		 //enter valid credentials before changing password
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
		 //enter new credentials
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest17() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();	 
		// driver.close();
		 driver.quit();
		   setup ();
		 
	 }
	 
	 
	 
	 
	 @Test
	 public  void LoginnTest18() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();	 
		 
		 //wait for 30 minutes without performing any operation
		 
		 
		 
		 
		 
		 
		 // after waiting for 30 minutes perform any action on application		 
		 
	 }
	 
	 
	 
	 
	 @Test
	 public  void LoginnTest19() throws IOException, InterruptedException{	
		 
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();	 
		 
		 
		 /*Navigate back to Login page and click on different options 
		  * like (Right Column options, Header options,
		  *  Menu Options, Footer options 
		  *  and any other options) (ER-2)*/
	//refer registration testcase
	 }
	 
	 
	 
	 @Test
	 public  void LoginnTest20() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
		 RegistrationPage RP=new RegistrationPage(driver);
		 LG.setMyAccount();
		 RP.setRegiopt();
		LG.setLoginPageLink();
		 
		
		
		 LG.setMyAccount();
		 RP.setRegiopt();
		 LG.setLoginRightCol();
		
		 
		 LG.setMyAccount();
		 LG.setLoginopt();	 
	 }
	 
	 
	 @Test
	 public  void LoginnTest21() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		
		 
		 
		 
		 
	 }
	 
	 
	 @Test
	 public  void LoginnTest22() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 
		 LG.setMyAccount();
		 LG.setLoginopt();
		
		 
		 
		 
	 }
	 
	 
	 
	 @Test
	 public  void LoginnTest23() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver);
		 
		 LG.setMyAccount();
		 LG.setLoginopt();
		
		 
		 
	 }

	// RegistrationPage RP=new RegistrationPage(driver);






}
