package com.opencart.TestCases;

import java.io.IOException;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_ForgottenPassword_004 extends BaseClass {
	
	
	
	 @Test
	 public  void ForgottenPasswordTest01() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogForgotpassword();
		 LG.setForgotPasswordEmail("sandip123sandesh@gmail.com");
		 LG.setLogForgotPasswordContinue();
		
		 
	 }
	 
/*

 //EMAIL CAN NOT BE RECEIVED(INTEGRATION TEST-CASE) ON GMAIL ACCOUNT
	
	 @Test
	 public  void ForgottenPasswordTest02() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("sandip1234@gmail.com");
		 LG.setLogEpassword("Sandesh123@");
		 LG.setLoginButton();	 
	 }
	 
	 */

	 

	 @Test
	 public  void ForgottenPasswordTest03() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest04() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 @Test
	 public  void ForgottenPasswordTest05() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest06() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest07() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest08() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest09() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 @Test
	 public  void ForgottenPasswordTest10() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest11() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest12() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 @Test
	 public  void ForgottenPasswordTest13() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 @Test
	 public  void ForgottenPasswordTest14() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest15() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest16() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogForgotpassword();
		  //Don't enter anything in email field
		 // LG.setLogEadress("prishahingmire123@gmail.com");
		 
		 String PLHEmail=LG.setForgotPasswordEmailPLH();		   
		    if(PLHEmail.equals("First Name")) {
		        	 Assert.assertTrue(true);
		        	 logger.info("Proper Placeholder texts is displayed in these fields");		
		        	 logger.info("Test-Case is PASSED");		
		     	    
		         }
		         else 
		         { 
		        	 Assert.assertTrue(false);
		    	 logger.info("Proper Placeholder texts is Not displayed in these fields");		
		    	 logger.info("Test-Case is FAILED");
		         }
	 }

	 
	
	
	 @Test
	 public  void ForgottenPasswordTest17() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
	
		LG.setLogForgotpassword();
	
		WebElement pseudoEle1=driver.findElement(By.cssSelector("#content > form > fieldset > div > label"));
	        String parentcolor1=pseudoEle1.getCssValue("color");
	     //   logger.info("parentcolor1==> "+parentcolor1);      
	        String parentcontent1=pseudoEle1.getCssValue("content");
	      //  logger.info("parentcontent1==> "+parentcontent1); 
		 
		 
		 String PseudoColor ;
		 PseudoColor = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('color');",pseudoEle1).toString();
		        logger.info("PseudoColor1==> "+PseudoColor);	       	      	      
		        String PseudoContent;
		        PseudoContent = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('content');",pseudoEle1).toString();
			    logger.info("PseudoContent1==> "+PseudoContent);
		 
	 }


	
	
	 
	     @Test
	     public  void ForgottenPasswordTest18() throws InterruptedException {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
	     Thread.sleep(3000);
	     Thread.sleep(3000);
	     LG.setLogForgotpassword();
	     Thread.sleep(3000);
	     LG.setForgotPasswordEmail("String Emailaddr");
		 LG.setLogForgotPasswordContinue(); 
		 
	 }
	     
	 

  
	     
	     @Test
	 public  void ForgottenPasswordTest19() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogForgotpassword();
		 driver.navigate().back();
		 String PageTitle =driver.getTitle();
		 logger.info(""+PageTitle);
		if(driver.getTitle().equals("Account Login")) {
		Assert.assertTrue(true);
		 logger.info("TestCase For Navigating to back page ="+PageTitle);
		 logger.info("TestCase is PASSED");
		}
		else {Assert.assertTrue(false);
		logger.info("TestCase is FAILED");}
			
	     
	     }
	     
    
	     
	     @Test
	     public  void ForgottenPasswordTest20() throws InterruptedException {	
		 LoginPage LG=new LoginPage(driver);
		 RegistrationPage RP=new RegistrationPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		// LG.setLogForgotpassword();
	
		 // 
		 Thread.sleep(3000);
         {WebElement ForgottenPasswordnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(3)"));
          Thread.sleep(3000); 
          ForgottenPasswordnavTo.click();
         }
if(driver.getTitle().equals("Forgot Your PPPPassword?")) {
	Assert.assertTrue(true);
	 logger.info(" User is navigated to 'Forgotten Password' page");
	 logger.info("TestCase is PASSED");
	
}else {
	
	logger.info("TestCase is FAILED");
    logger.info(" User is not navigated to 'Forgotten Password' page");
		Assert.assertTrue(false);
	logger.info("TestCase is FAILED");
	 logger.info(" User is navigated to 'Forgotten Password' page");
	 }
	     }}	

	 
	     /* 
	 	 
	 @Test
	 public  void ForgottenPasswordTest21() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest22() throws InterruptedException {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("prishahingmire123@gmail.com");
		 Thread.sleep(3000);
		 LG.setLogForgotpassword(); 
		WebElement ForfotEmail=driver.findElement(By.id("input-email"));
	String ForgottEmail=ForfotEmail.getText();// LG.setForgotPasswordEmail(BaseURL);
	logger.info("ForgottEmail"+ForgottEmail);
	if(ForfotEmail.getText().equals("prishahingmire123@gmail.com")) {Assert.assertTrue(true); //prishahingmire123@gmail.com
	 logger.info(" User is   not navigated to 'Forgotten Password' page");
	 logger.info("TestCase is PASSED");
	 }else {
		 Assert.assertTrue(false);
			logger.info("TestCase is FAILED");	 
	 }
	 }}

	 /*	 
	 
	 @Test
	 public  void ForgottenPasswordTest23() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 
	 @Test
	 public  void ForgottenPasswordTest24() {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
		 
	 }

	 
	 @Test
	 public  void ForgottenPasswordTest25()
	 {	
		 LoginPage LG=new LoginPage(driver);
		 LG.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("");
		 LG.setLogEpassword("");
		 LG.setLoginButton();
	 
	 
	 }
   */
