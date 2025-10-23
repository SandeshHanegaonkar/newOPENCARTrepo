package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.AffiliatePage;
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.MyAccountPage;

public class TS_Affiliate_25 extends BaseClass {

	
	 @Test
	public void Affiliate_001() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		//LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
	LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	 @Test
	public void Affiliate_002() {
    AffiliatePage affi=new AffiliatePage(driver);
	LoginPage LP=new LoginPage(driver);
	MyAccountPage  MYACC=new MyAccountPage(driver);
	LP.setLogin();
	affi.setRegForAffiliateAcc();
	affi.setAffiliateCompany("");
	affi.setAffiliateWebsite("");
	affi.setAffiliateTax("");
	affi.setAffiliateChequeRadio();
	affi.setAffiliateChequePayee();
	affi.setAffiliateAboutUsLink();
	affi.setAffiliateContinueBtn();
	LP.setMyAccount();
	LP.setLogOutDropDown();
		
	}
	
	
	
	
	 @Test
	public void Affiliate_003() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	 @Test
	public void Affiliate_004() throws InterruptedException {
		
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	 @Test
	public void Affiliate_005() throws InterruptedException {
		 AffiliatePage affi=new AffiliatePage(driver);
		 LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	 @Test
	public void Affiliate_006() throws InterruptedException {
		 AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	 @Test
	public void Affiliate_007() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	 @Test
	public void Affiliate_008() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	 @Test
	public void Affiliate_009() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();	
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	 @Test
	public void Affiliate_010() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	 @Test
	public void Affiliate_011() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			}
	
	
	 @Test
	public void Affiliate_012() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	 @Test
	 public void Affiliate_013() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	 @Test
	 public void Affiliate_014() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	 @Test
	public void Affiliate_015() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	 @Test
	public void Affiliate_016() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	 @Test
	public void Affiliate_017() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	 @Test
	public void Affiliate_018() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	 @Test
	public void Affiliate_019() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	  @Test
	public void Affiliate_020() throws InterruptedException {
		  AffiliatePage affi=new AffiliatePage(driver);
			LoginPage LP=new LoginPage(driver);
			MyAccountPage  MYACC=new MyAccountPage(driver);
			LP.setLogin();
			affi.setRegForAffiliateAcc();
			affi.setAffiliateCompany("");
			affi.setAffiliateWebsite("");
			affi.setAffiliateTax("");
			affi.setAffiliateChequeRadio();
			affi.setAffiliateChequePayee();
			affi.setAffiliateAboutUsLink();
			affi.setAffiliateContinueBtn();
			LP.setMyAccount();
			Thread.sleep(3000);
		LP.setLogOutDropDown();
				
	}
	
	
	
	
	
	  @Test
	public void Affiliate_021() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	  @Test
	public void Affiliate_022() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	  @Test
	public void Affiliate_023() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
		
	}
	
	
	
	  @Test
	public void Affiliate_024() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	
	
	  @Test
	public void Affiliate_025() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	
	
	  @Test
	public void Affiliate_026() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	  }
	
	
	
	  @Test
	public void Affiliate_027() throws InterruptedException {
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();	
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}
	

    @Test
	public void AffiliateTest_028() throws InterruptedException {
		
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	
	}
	
	
	@Test
	public void AffiliateTest_029() throws InterruptedException {
		
		AffiliatePage affi=new AffiliatePage(driver);
		LoginPage LP=new LoginPage(driver);
		MyAccountPage  MYACC=new MyAccountPage(driver);
		LP.setLogin();
		affi.setRegForAffiliateAcc();
		affi.setAffiliateCompany("");
		affi.setAffiliateWebsite("");
		affi.setAffiliateTax("");
		affi.setAffiliateChequeRadio();
		affi.setAffiliateChequePayee();
		affi.setAffiliateAboutUsLink();
		affi.setAffiliateContinueBtn();
		LP.setMyAccount();
		Thread.sleep(3000);
	LP.setLogOutDropDown();
			
	}

	
}
