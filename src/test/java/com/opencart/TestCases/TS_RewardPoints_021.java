package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyOrdersPage;

public class TS_RewardPoints_021 extends BaseClass {

	@Test
	public void RewardPoints_001() throws InterruptedException {
		LoginPage LP=new LoginPage(driver);
	/*	LP.setMyAccount();
		Thread.sleep(2000);
		LP.setLogOutDropDown();
		Thread.sleep(2000);*/
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
		Thread.sleep(2000);
		Thread.sleep(2000);
		LP.setMyAccount();
		Thread.sleep(2000);
		Thread.sleep(2000);
		LP.setLogOutDropDown();
		
		
	}
	
	
	@Test
	public void RewardPoints_002() throws InterruptedException {
		LoginPage LP=new LoginPage(driver);
		
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
		Thread.sleep(2000);
		Thread.sleep(2000);
		LP.setMyAccount();
		Thread.sleep(2000);
		Thread.sleep(2000);
		LP.setLogOutDropDown();
	}
	
	
	
	@Test
	public void RewardPoints_003() throws InterruptedException {
		
		LoginPage LP=new LoginPage(driver);
		//LP.setLogOutDropDown();
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
	
		 Thread.sleep(2000);
			LP.setMyAccount();
			Thread.sleep(2000);
			LP.setLogOutDropDown();
	}
	
	
	
	
	@Test
	public void RewardPoints_004() {
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
		
		LP.setMyAccount();
		LP.setLogOutDropDown();
	}
	
	
	
	@Test
	public void RewardPoints_005() throws InterruptedException {
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
		Thread.sleep(2000);
		LP.setMyAccount();
		Thread.sleep(2000);
		LP.setLogOutDropDown();
	}
	
	
	
	@Test
	public void RewardPoints_006() throws InterruptedException {
		
		LoginPage LP=new LoginPage(driver);
	  //  LP.setLogOutDropDown();
	 //   LP.setMyAccount();
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();	
		Thread.sleep(2000);
		LP.setMyAccount();
		Thread.sleep(2000);
		Thread.sleep(2000);
		LP.setLogOutDropDown();
	
	}
	
	
	
	
	
	
	@Test
	public void RewardPoints_007() throws InterruptedException {
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
		 Thread.sleep(2000);
			LP.setMyAccount();
			Thread.sleep(2000);
			LP.setLogOutDropDown();	
			}
	
	
	
	
	@Test
	public void RewardPoints_008() throws InterruptedException {
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
		 Thread.sleep(2000);
			LP.setMyAccount();
			Thread.sleep(2000);
			LP.setLogOutDropDown();
			
	}
	
	
	
	
	
	@Test
	public void RewardPoints_009() throws InterruptedException {
		
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();	
		
		 Thread.sleep(2000);
			LP.setMyAccount();
			Thread.sleep(2000);
			LP.setLogOutDropDown();
	}
	
	
	
	@Test
	public void RewardPoints_010() throws InterruptedException {
		
		
		LoginPage LP=new LoginPage(driver);
		LP.setLogin();
		MyOrdersPage myorder=new MyOrdersPage(driver);
		myorder.setRewardPointsCol();
		 Thread.sleep(2000);
			LP.setMyAccount();
			Thread.sleep(2000);
			LP.setLogOutDropDown();
	}

	
}
