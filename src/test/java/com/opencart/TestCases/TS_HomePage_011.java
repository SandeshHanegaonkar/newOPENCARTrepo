package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.AddToCartPage;
import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;

public class TS_HomePage_011 extends BaseClass {

	
	
	@Test
	
	public void HomePageTest_001() {
		
		HeaderFooterMenuOptionsPage HeadFoot=new HeaderFooterMenuOptionsPage(driver);	
	    AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
		LP.setSearchBox("iMac");
		LP.setSearchBtn();
		ATC.setAddToCartDirect();
		ATC.setShoppingCart_Link_SearchedProduct();  //OR direct???
	}
	
	
@Test
	
	public void HomePageTest_002() {}
	
	
	
	
@Test

public void HomePageTest_003() {}
	
	
@Test

public void HomePageTest_004() {}
	
	
	
@Test

public void HomePageTest_005() {}
	
	
@Test

public void HomePageTest_006() {}
	
	
	
@Test

public void HomePageTest_007() {}
	
	
	
@Test

public void HomePageTest_008() {}
	
	
@Test

public void HomePageTest_009() {}
	
	

@Test

public void HomePageTest_010() {}


}