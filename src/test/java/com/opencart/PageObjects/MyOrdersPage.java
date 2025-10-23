package com.opencart.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

public class MyOrdersPage extends BaseClass {

	
	  public MyOrdersPage(WebDriver rdriver) {
		driver=rdriver;
	      PageFactory.initElements(rdriver,this);
	    }

	
					@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[1]/li[1]/a[1]")
			        WebElement ViewYrOrderHistory;
					
					@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[1]/li[2]/a[1]")
			        WebElement Downloads;
					
									
					@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[1]/li[3]/a[1]")
					WebElement YrRewardPoints;
							
							
					
					@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[2]/li[4]/a[1]")
					WebElement ViewYrReturnRequests;
											
					@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[2]/li[5]/a[1]")
					WebElement YrTransactions;
									
					@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/ul[2]/li[6]/a[1]")
					WebElement ReccuringPayments;
					
					
					@FindBy(xpath="/html[1]/body[1]/div[2]/div[2]/aside[1]/div[1]/a[9]")
					WebElement ReccuringPaymentsCol;
					
					
					
					
					
					
					@FindBy(css="#column-right > div > a:nth-child(6)")
					WebElement OrderHistoryRightCol;

	public void setViewYrOrderHistoryLink() {ViewYrOrderHistory.click();}
	
	
	public void setDownloadsLink() {Downloads.click();}
	
	
	public void setYrRewardPointsLink() {YrRewardPoints.click();}
	
	
	
	
	
	public void setViewYrReturnRequestsLink() {ViewYrReturnRequests.click();}
	
   
	public void setYrTransactionsLink() {YrTransactions.click();}
	
	
	public void setReccuringPaymentsLink() {ReccuringPayments.click();}
	
	public void setReccuringPaymentsColLink() {ReccuringPaymentsCol.click();}
	
	
	
	
	
	public void setOrderHistoryRightCol() {OrderHistoryRightCol.click();}
	
	//MyAccount                             /html/body/nav/div/div[2]/ul/li[2]/ul/li[1]/a
	//OrderHistoryDropDown					/html/body/nav/div/div[2]/ul/li[2]/ul/li[2]/a
	//TransactionsDropDown                  /html/body/nav/div/div[2]/ul/li[2]/ul/li[3]/a							
	//DownloadsDropDown                             /html/body/nav/div/div[2]/ul/li[2]/ul/li[4]/a
	//LogOutDropDown					/html/body/nav/div/div[2]/ul/li[2]/ul/li[5]/a
	
	
	
	
	@FindBy(xpath="/html/body/nav/div/div[2]/ul/li[2]/ul/li[1]/a")
	WebElement MyAccountDropDown;
	
	
	@FindBy(xpath="/html/body/nav/div/div[2]/ul/li[2]/ul/li[2]/a")
	WebElement OrderHistoryDropDown ;
	

	@FindBy(xpath="/html/body/nav/div/div[2]/ul/li[2]/ul/li[3]/a")
	WebElement TransactionsDropDown ;
	

	@FindBy(xpath="/html/body/nav/div/div[2]/ul/li[2]/ul/li[4]/a")
	WebElement DownloadsDropDown;
	
	
	@FindBy(xpath="/html/body/nav/div/div[2]/ul/li[2]/ul/li[5]/a")
	WebElement LogOutDropDown ;
	
	
	
	
	


	
	
	
	
	
	
	
	
	@FindBy(xpath="/html/body/div[2]/div/aside/div/a[11]-"
			+ "")
	WebElement ReturnsCol;
	
	
	
	
	
	
	public void setReturnsCol(){
		ReturnsCol.click();
		}
	
	
			
			
			
			
			
	///html/body/div[2]/div/aside/div/a[9]		
	@FindBy(xpath="/html/body/div[2]/div/aside/div/a[9]")
	WebElement RewardPointsCol ;
	
	public void setRewardPointsCol() {RewardPointsCol.click();}
	
	
	
	
	
	public void setMyAccountDropDown() {MyAccountDropDown.click();}
	
	
	public void setOrderHistoryDropDown() {OrderHistoryDropDown.click();}
	
	
	public void setTransactionsDropDown() {TransactionsDropDown.click();}
	
	
	public void setDownloadsDropDown() {DownloadsDropDown.click();}
	
	
	public void setLogOutDropDown() {LogOutDropDown.click();}
	
	
	
}
