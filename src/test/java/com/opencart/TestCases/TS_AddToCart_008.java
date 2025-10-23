package com.opencart.TestCases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.opencart.PageObjects.AddToCartPage;
import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.ShoppingCartPage;


public class TS_AddToCart_008 extends BaseClass {
	
	@Test
	public void ProductDisplayPageTest_001 () throws InterruptedException {
		LoginPage LG=new LoginPage(driver);
		ShoppingCartPage SC=new ShoppingCartPage(driver);
		AddToCartPage ATC=new AddToCartPage(driver); 
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
        LG.setSearchBtn();
        Thread.sleep(3000);
        Thread.sleep(3000);
        HF.setListIMG();
        ATC.setAddToCartSearchedProduct();
        Thread.sleep(3000);
        Thread.sleep(3000);
        Thread.sleep(3000);
        SC.setShoppingCart_Link_SeacrhProduct();
        Thread.sleep(3000);
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("#search > input")).clear();
        
       
        
	}
	
	
	@Test
	
	public void AddToCartTest_002 () throws InterruptedException {
		
		LoginPage LP=new LoginPage(driver);
		ShoppingCartPage SC=new ShoppingCartPage(driver);
		AddToCartPage ATC=new AddToCartPage(driver); 
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		LP.setLogin();
		//A PRODUCT IS ADDED TO WISHLIST
		ATC.setWishListheader();
		
		
	}

	
	@Test
	
	public void AddToCartTest_003 () throws InterruptedException {
		LoginPage LG=new LoginPage(driver);
		ShoppingCartPage SC=new ShoppingCartPage(driver);
		AddToCartPage ATC=new AddToCartPage(driver); 
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
        LG.setSearchBtn();
        Thread.sleep(3000);
        Thread.sleep(3000);
        Thread.sleep(3000);
        ATC.setAddToCartDirect();
       // Thread.sleep(3000);
      //  Thread.sleep(3000);
      //  ATC.setAddToCartFeature();
        
		
	}
	
	
	
	@Test
	public void AddToCartTest_004 () throws InterruptedException {
		LoginPage LG=new LoginPage(driver);
		ShoppingCartPage SC=new ShoppingCartPage(driver);
		AddToCartPage ATC=new AddToCartPage(driver); 
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("Apple Cinema 30\"");
        LG.setSearchBtn();
        Thread.sleep(6000);
        HF.setListIMG();
        Thread.sleep(6000);
        ATC.setAddToCartSearchedProduct();
        Thread.sleep(6000);
      //  SC.setShoppingCart_Link_SeacrhProduct();
        
	}
	
	
	
	@Test
	public void AddToCartTest_005 () throws InterruptedException {
		LoginPage LG=new LoginPage(driver);
		ShoppingCartPage SC=new ShoppingCartPage(driver);
		AddToCartPage ATC=new AddToCartPage(driver); 
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		HF.setDextopnavTo();
		HF.setShowAllDextopnavTo();
		HF.setMACDextopSubCategoryOption();
		HF.setAddToCartMACDextopBTN();
		Thread.sleep(6000);;
		SC.setShoppingCart_Link_MACDextop();
		//COMPLETED
	}
	
	
	
	
	@Test
	public void AddToCartTest_006 () throws InterruptedException   
	{
		LoginPage LG=new LoginPage(driver);
		ShoppingCartPage SC=new ShoppingCartPage(driver);
		AddToCartPage ATC=new AddToCartPage(driver); 
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		Thread.sleep(6000);
		ATC.setAddToCartFeaturedProduct();
	    Thread.sleep(6000);
	    SC.setShoppingCart_Link_FeaturedProduct();
	}


	
	@Test
	public void AddToCartTest_007 () throws InterruptedException 
	{
		LoginPage LG=new LoginPage(driver); 
		ShoppingCartPage SC=new ShoppingCartPage(driver);
		AddToCartPage ATC=new AddToCartPage(driver); 
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);
		   // RegistrationPage RP=new RegistrationPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
			LG.setSearchBox("iMac");
			LG.setSearchBtn();
			HF.setCompareThisProductDirect();
			HF.SetProductComparisonDirect();
			driver.findElement(By.cssSelector("#search > input")).clear();
	}
	
	//COMMPLETED ALL TTEST-CASES
	
	

}
