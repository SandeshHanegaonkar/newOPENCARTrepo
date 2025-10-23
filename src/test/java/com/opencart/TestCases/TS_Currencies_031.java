package com.opencart.TestCases;

import org.testng.annotations.Test;

import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;

public class TS_Currencies_031 extends BaseClass{

	
	
	@Test
	public void CurrenciesTest_01() {
		
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setHCurrencyDropDown();
		HF.setHCurrencyEuro();
		
	}
	
	

	
	@Test
	public void CurrenciesTest_02() {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setHCurrencyDropDown();
		HF.setHCurrencyPound();
		
		
		
		
		
	}
	
	

	@Test
	public void CurrenciesTest_03() {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setHCurrencyDropDown();
		HF.setHCurrencyDoller();
		
	}	
		
		
		

}
