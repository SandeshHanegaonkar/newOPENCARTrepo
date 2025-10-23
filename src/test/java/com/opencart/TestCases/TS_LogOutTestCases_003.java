package com.opencart.TestCases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_LogOutTestCases_003 extends BaseClass {

	 @Test
	 public  void LogOutTest01() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		 
		 LGO.setMyAccount();
		 LGO.setLogOutDropDown();
		 LGO.setLogOutContinueBtn(); //LogOutContinueBtn
	 
	 }
	 
	
	 
	 @Test
	 public  void LogOutTest02() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		 LGO.setLogOutRightCol();
		 LGO.setLogOutContinueBtn(); 
		// LGO.setMyAccountDrop();	
		 }
	 
	 
	 
	 @Test
	 public  void LogOutTest03() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		 driver.close();
		 setup();
	 }
	 
	 
	 
	 @Test
	 public  void LogOutTest04() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		 LGO.setMyAccount();
		 LGO.setLogOutDropDown();
		 //BROWSERBACKBUTTON CKICK
	 }
	 
	 
	 
	 @Test
	 public  void LogOutTest05() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		 LGO.setMyAccount();
		//Logout option should not be visible before user logged in 
		 
	 }
	 
	 
	 @Test
	 public  void LogOutTest06() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		 RegistrationPage RP=new RegistrationPage(driver);
		 LGO.setMyAccount();
		 RP.setRegiopt();
		
	 }
	 
	 
	 
	 @Test
	 public  void LogOutTest07() throws IOException, InterruptedException{	
	
	/* Different Browsers and different devices are used in this test-cases	 
		 
		 LoginPage LGO=new LoginPage(driver);
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		 
		 */
		 
	 }
	 
	 
	 
	 
	 @Test
	 public  void LogOutTest08() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		//login with valid credentials
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		
		 //logout
		 LGO.setMyAccount();
		 LGO.setLogOutDropDown();
		
		//Login with same or different login credentials 
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		 
	 }
	 
	 
	 
	 @Test
	 public  void LogOutTest09() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
			//login with valid credentials
			 LGO.setMyAccount();
			 LGO.setLoginopt();
			 LGO.setLogEadress("");
			 LGO.setLogEpassword("");
			 LGO.setLoginButton();
			
			 //logout
			 LGO.setMyAccount();
			 LGO.setLogOutDropDown();
			
			//Login with same or different login credentials 
			 LGO.setMyAccount();
			 LGO.setLoginopt();
			 LGO.setLogEadress("");
			 LGO.setLogEpassword("");
			 LGO.setLoginButton();
			 
			 
	 //   Validate pagetitle,Breadcrumb,ETc.
		 
	 }
	 
	 
	 
	 
	 @Test
	 public  void LogOutTest10() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		
		 //User should be logged in
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		
		 //Logout
		 LGO.setMyAccount();
		 LGO.setLogOutDropDown();
	
	 }
	 
	 
	 
	 @Test
	 public  void LogOutTest11() throws IOException, InterruptedException{	
		 LoginPage LGO=new LoginPage(driver);
		//User should be login
		 LGO.setMyAccount();
		 LGO.setLoginopt();
		 LGO.setLogEadress("");
		 LGO.setLogEpassword("");
		 LGO.setLoginButton();
		
		 //logout
		 LGO.setMyAccount();
		 LGO.setLogOutDropDown();
		 
	 }
	 
	 
	
	
	
}
