package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyAccountPage;
import com.opencart.PageObjects.MyOrdersPage;

public class TS_ProductReturn_019 extends BaseClass {
    @Test
	public void ProductReturn_001() {
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		Myorder.setOrderHistoryRightCol();
		
		
	}
	
	
    @Test
	public void ProductReturn_002() {
		
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		
		Myorder.setOrderHistoryRightCol();
		
		
	}
	
	
	
	
    @Test
	public void ProductReturn_003() {
		
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();
		
		
		
		
	}
	
	
	
	
    @Test
	public void ProductReturn_004() {	
	MyOrdersPage Myorder=new MyOrdersPage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setMyAccount();
	LP.setMyAccountDrop();
	Myorder.setOrderHistoryRightCol();
	}
	
	
	
    @Test
	public void ProductReturn_005() {
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();
		
	}
	
	
	
    @Test
	public void ProductReturn_006() {
		
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();
		
		
	}
	
	
	
    @Test
	public void ProductReturn_007() {
		
		
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();
		
		
		
	}
	
	
	
	
    @Test
	public void ProductReturn_008() {
		
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();
		
		
		
	}
	
	
	
	
	
    @Test
	public void ProductReturn_009() {
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();
		
		
	}
	
	
	
	
	
    @Test
	public void ProductReturn_010() {
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();	
		
		
	}
	
	
	
	
	@Test
	public void ProductReturn_011() {
		
		MyOrdersPage Myorder=new MyOrdersPage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setMyAccount();
		LP.setMyAccountDrop();
		Myorder.setOrderHistoryRightCol();	
		
		
		
	}
	
	
	
}