package com.opencart.TestCases;

import org.testng.annotations.Test;
 
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyAccountPage;
import com.opencart.PageObjects.MyOrdersPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_OrderHistory_017 extends BaseClass {

	
	
	@Test
  public void OrderHistoryTest_001() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		
	    Thread.sleep(8000);
		 RP.setMyAccount();
		 Thread.sleep(2000);
    	 LP.setLoginopt();
   
	    LP.setLogEadress("sandip1234sandesh@gmail.com");
	    LP.setLogEpassword("Sandesh123@");
	    LP.setLoginButton();
    	Myorder.setViewYrOrderHistoryLink();
		LP.setMyAccount();
		Thread.sleep(3000);
	
      LP.setLogOutDropDown();
		
	}
	
	
	@Test
  public void OrderHistoryTest_002() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		//RegistrationPage RP=new RegistrationPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LoginPage LG=new LoginPage(driver);
		Thread.sleep(3000);
		RP.setMyAccount();
		LG.setLoginopt();
	    LG.setLogEadress("sandip1234sandesh@gmail.com");
		LG.setLogEpassword("Sandesh123@");
		LG.setLoginButton();
		Myorder.setOrderHistoryDropDown();
		LP.setMyAccount();
		Thread.sleep(3000);
	    LP.setLogOutDropDown();
	}
	
	
	@Test
  public void OrderHistoryTest_003() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		 LoginPage LG=new LoginPage(driver);
		 Thread.sleep(3000);
		 RP.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("sandip1234sandesh@gmail.com");
		 LG.setLogEpassword("Sandesh123@");
		 LG.setLoginButton();
		 Myorder.setOrderHistoryRightCol();
		 LP.setMyAccount();
	   	//Thread.sleep(3000);
	     LP.setLogOutDropDown();
	}
  
	@Test
  public void OrderHistoryTest_004() throws InterruptedException	{
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		RegistrationPage RP=new RegistrationPage(driver);
		LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	 LoginPage LG=new LoginPage(driver);
	 Thread.sleep(3000);
	 RP.setMyAccount();
	 LG.setLoginopt();
	 LG.setLogEadress("sandip1234sandesh@gmail.com");
	 LG.setLogEpassword("Sandesh123@");
	 LG.setLoginButton();
	LP.setMyAccount();
	//Thread.sleep(3000);
LP.setLogOutDropDown();
	}
  
  
	@Test
  public void OrderHistoryTest_005() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		RP.setMyAccount();
		LP.setLogin();
		LP.setMyAccount();
		//Thread.sleep(3000);
	LP.setLogOutDropDown();
		}
  
  
	@Test
  public void OrderHistoryTest_006() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LoginPage LG=new LoginPage(driver);
		Thread.sleep(3000);
		RP.setMyAccount();
		LG.setLoginopt();
		LG.setLogEadress("sandip1234sandesh@gmail.com");
	    LG.setLogEpassword("Sandesh123@");
	    LG.setLoginButton();
		LP.setMyAccount();
		Thread.sleep(3000);
    	LP.setLogOutDropDown();
	}
  
	
	@Test
  public void OrderHistoryTest_007() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		 LoginPage LG=new LoginPage(driver);
		 Thread.sleep(3000);
		 RP.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("sandip1234sandesh@gmail.com");
		 LG.setLogEpassword("Sandesh123@");
		 LG.setLoginButton();
		 LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
	}
  
	
	@Test
  public void OrderHistoryTest_008() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		 LoginPage LG=new LoginPage(driver);
		 Thread.sleep(3000);
		 RP.setMyAccount();
		 LG.setLoginopt();
		 LG.setLogEadress("sandip1234sandesh@gmail.com");
		 LG.setLogEpassword("Sandesh123@");
		 LG.setLoginButton();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
	}
  
  
	
	
	@Test
  public void OrderHistoryTest_009() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		RP.setMyAccount();
		LP.setLoginopt();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
	}
  
  
  
  
	@Test
  public void OrderHistoryTest_010() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		RP.setMyAccount();
		LP.setLoginopt();
		LP.setMyAccount();
		Thread.sleep(3000);
	    LP.setLogOutDropDown();
	}
  
  
  
	
	
	@Test
  public void OrderHistoryTest_011() throws InterruptedException	{
		 RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		RP.setMyAccount(); 
		LP.setLoginopt();
		Thread.sleep(3000);
	   LP.setLogOutDropDown();
	}
  
  
	
	@Test
  public void OrderHistoryTest_012() throws InterruptedException	{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
        RP.setMyAccount();
		LP.setLoginopt();
		LP.setMyAccount();
		//Thread.sleep(3000);
	LP.setLogOutDropDown();
	}
 
	
}
