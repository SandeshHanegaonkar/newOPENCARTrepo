package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyAccountPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_ChangePasword_015 extends BaseClass {

	

@Test
public void ChangePasswordTest_001() throws InterruptedException { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	//RP.setMyAccount();
	//LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}
	

@Test
public void ChangePasswordTest_002() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	//LP.setLogOutDropDown();
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	//RP.setMyAccount();
	//LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}


@Test
public void ChangePasswordTest_003() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	//RP.setMyAccount();
	//LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	RP.setMyAccount();
	LP.setLogOutDropDown();
	}




@Test
public void ChangePasswordTest_004() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	//RP.setMyAccount();
	//LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	RP.setMyAccount();
	LP.setLogOutDropDown();
	}





@Test
public void ChangePasswordTest_005() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	//RP.setMyAccount();
	//LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}




@Test
public void ChangePasswordTest_006() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	//RP.setMyAccount();
	//LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}




@Test
public void ChangePasswordTest_007() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}




@Test
public void ChangePasswordTest_008() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}




@Test
public void ChangePasswordTest_009() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}


@Test
public void ChangePasswordTest_010() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();	//RP.setMyAccount();
	//LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}


@Test
public void ChangePasswordTest_011() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}	



@Test
public void ChangePasswordTest_012() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}

@Test
public void ChangePasswordTest_013() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	MYACC.setEditAccountInfoLink();
	LP.setMyAccount();
	LP.setLogOutDropDown();
	}
	
	
}