package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyAccountPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_MyAccountInformation_014 extends BaseClass{

	
	
	
	@Test
	public void MyAccountInformationTest_001() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	}

@Test
public void MyAccountInformationTest_002() {//myaccdrop  /html/body/nav/div/div[2]/ul/li[2]/ul/li[1]/a
	RegistrationPage RP=new RegistrationPage(driver);//EditAcc_col /html/body/div[2]/div/aside/div/a[2]
	LoginPage LP=new LoginPage(driver);
	
	LP.setMyAccount();
	LP.setMyAccountDrop();
//	RP.setMyAccount();
	//LP.setMyAccountDrop();
	
}

//text= Edit your account information
@Test
public void MyAccountInformationTest_003() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
	LP.setMyAccount();
	LP.setMyAccountDrop();
	HF.setFSiteMap();
}



@Test
public void MyAccountInformationTest_004() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
}


@Test
public void MyAccountInformationTest_005() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	}


@Test
public void MyAccountInformationTest_006() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	}


@Test
public void MyAccountInformationTest_007() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	}


@Test
public void MyAccountInformationTest_008() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	}




@Test
public void MyAccountInformationTest_009() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	}


@Test
public void MyAccountInformationTest_010() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();	}


@Test
public void MyAccountInformationTest_011() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	MYACC.setEditAccountInfoLink();
	}



@Test
public void MyAccountInformationTest_012() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	}



@Test
public void MyAccountInformationTest_013() { 
	RegistrationPage RP=new RegistrationPage(driver);
	LoginPage LP=new LoginPage(driver);
	LP.setLogin();
	RP.setMyAccount();
	LP.setMyAccountDrop();
	}


}

