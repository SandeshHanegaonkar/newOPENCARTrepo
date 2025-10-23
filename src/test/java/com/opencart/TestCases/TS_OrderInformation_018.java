package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyAccountPage;
import com.opencart.PageObjects.MyOrdersPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_OrderInformation_018 extends BaseClass {

	
	@Test
	public void OrderInformation_001() throws InterruptedException{
		
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	Thread.sleep(9000);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	RP.setMyAccount();
	LP.setLoginopt();
	Thread.sleep(2000);
	Myorder.setOrderHistoryRightCol();
	
	
	}
	
	
	
	
	
	
	
	
	
	
	@Test
	public void OrderInformation_002() throws InterruptedException{

		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	Thread.sleep(9000);
	RP.setMyAccount();
	LP.setLoginopt();
	Thread.sleep(2000);
    Myorder.setOrderHistoryRightCol();
	}
	
	
	
	
	
	
	@Test
	public void OrderInformation_003() throws InterruptedException{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	Thread.sleep(9000);
	RP.setMyAccount();
	LP.setLoginopt();
	Thread.sleep(2000);
		Myorder.setOrderHistoryRightCol();
	}
	
	
	
	
	
	
	
	@Test
	public void OrderInformation_004() throws InterruptedException{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	Thread.sleep(9000);
	RP.setMyAccount();
	LP.setLoginopt();
	Thread.sleep(2000);
	Myorder.setOrderHistoryRightCol();
	}
	
	
	
	
	
	
	
	@Test
	public void OrderInformation_005() throws InterruptedException{
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	Thread.sleep(9000);
	RP.setMyAccount();
	LP.setLoginopt();
	Thread.sleep(2000);
		Myorder.setOrderHistoryRightCol();
	}
	
	
	
	
	
	
	
	@Test
	public void OrderInformation_006(){
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	RP.setMyAccount();
	LP.setLoginopt();
		Myorder.setOrderHistoryRightCol();
	}
	
	
	
	
	
	
	
	
	
	@Test
	public void OrderInformation_007(){
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	RP.setMyAccount();
	LP.setLoginopt();
		Myorder.setOrderHistoryRightCol();
	}
	
	
	
	
	
	
	
	@Test
	public void OrderInformation_008(){
		RegistrationPage RP=new RegistrationPage(driver);
		MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	RP.setMyAccount();
	LP.setLoginopt();
		Myorder.setOrderHistoryRightCol();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
