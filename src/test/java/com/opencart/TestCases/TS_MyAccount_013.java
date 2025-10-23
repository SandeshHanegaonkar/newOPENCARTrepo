package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.RegistrationPage;

@Test
public class TS_MyAccount_013 extends BaseClass {
	public void MyAccountTest() throws InterruptedException {LoginPage LP=new LoginPage(driver);
	RegistrationPage RP=new RegistrationPage(driver);
	
	LP.setLogin();
	Thread.sleep(3000);
	Thread.sleep(3000);
	RP.setMyAccount();
	Thread.sleep(3000);
	Thread.sleep(3000);
	LP.setMyAccountDrop();
	}
	
	@Test
	public void MyAccountTest001() throws InterruptedException {LoginPage LP=new LoginPage(driver);
	RegistrationPage RP=new RegistrationPage(driver);
	LP.setLogin();
	Thread.sleep(3000);
	Thread.sleep(3000);
	RP.setMyAccount();
	Thread.sleep(3000);
	Thread.sleep(3000);
	LP.setMyAccountDrop();
	}
	
	@Test
	public void MyAccountTest002() {LoginPage LP=new LoginPage(driver);
	LP.setLogin();}
	
	
	@Test
	public void MyAccountTest003() {LoginPage LP=new LoginPage(driver);
	LP.setLogin();}
	
	
	
	@Test
	public void MyAccountTest004() {LoginPage LP=new LoginPage(driver);
	LP.setLogin();}
	
	
	
	
	@Test
	public void MyAccountTest005() {LoginPage LP=new LoginPage(driver);
	LP.setLogin();}
	
	
	
	@Test
	public void MyAccountTest006() {LoginPage LP=new LoginPage(driver);
	LP.setLogin();}
	
	
	
	@Test
	public void MyAccountTest007() {LoginPage LP=new LoginPage(driver);
	LP.setLogin();}
	
	
	@Test
	public void MyAccountTest008() {LoginPage LP=new LoginPage(driver);
	}
	
	@Test
	
	public void MyAccountTest009() {
		LoginPage LP=new LoginPage(driver);
	}
	
	
		
	

}
