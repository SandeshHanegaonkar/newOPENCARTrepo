package com.opencart.TestCases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.opencart.PageObjects.AddToCartPage;
import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.ShoppingCartPage;

public class TS_ShoppingCart_010 extends BaseClass {
	
	/*
@Test
	public void ShoppingCartTest_001() throws InterruptedException {
	HeaderFooterMenuOptionsPage HeadFoot=new HeaderFooterMenuOptionsPage(driver);	
    AddToCartPage ATC=new AddToCartPage(driver);
	LoginPage LP=new LoginPage(driver);
	Thread.sleep(3000);
	Thread.sleep(3000);
	driver.findElement(By.cssSelector("#search > input")).clear();
	LP.setSearchBox("iMac");
	Thread.sleep(3000);
	
	LP.setSearchBtn();
	
	HeadFoot.setListIMG();
	Thread.sleep(3000);
	Thread.sleep(3000);
	ATC.setAddToCartSearchedProduct();
	//Thread.sleep(3000);
//	ATC.setShoppingCart_Link_SearchedProduct();
	//L
	}
	





	@Test
	public void ShoppingCartTest_002() throws InterruptedException   {
		HeaderFooterMenuOptionsPage HeadFoot=new HeaderFooterMenuOptionsPage(driver);	
	    AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
		ShoppingCartPage SC=new ShoppingCartPage(driver);
	//	driver.findElement(By.cssSelector("#search > input")).clear();
		LP.setSearchBox("iMac");
		LP.setSearchBtn();
		
		//Thread.sleep(8000);
	    ATC.setAddToCartDirect();
	    //  Thread.sleep(3000);
	    // SC.setShoppingCart_Link_Direct();
	}
	*/
	
	@Test	
	public void ShoppingCartTest_003() throws InterruptedException {
		HeaderFooterMenuOptionsPage HF=new HeaderFooterMenuOptionsPage(driver);	
	    AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
		Thread.sleep(3000);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(9000);
			
	        ATC.setAddToCartDirect();
	      //  HF.setFSiteMap();
	}  
	
	
	@Test
	public void ShoppingCartTest_004() {
		ShoppingCartPage SC=new ShoppingCartPage(driver);
	//	SC.setShoppingCart_Button();
		    LoginPage LP=new LoginPage(driver);
			
	}

	
	
	@Test
	public void ShoppingCartTest_005() throws InterruptedException {
		    AddToCartPage ATC=new AddToCartPage(driver);
		    LoginPage LP=new LoginPage(driver);
		    HeaderFooterMenuOptionsPage HeadFoot=new HeaderFooterMenuOptionsPage(driver);	
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			Thread.sleep(3000);
			LP.setSearchBtn();
			Thread.sleep(11000);
			ATC.setAddToCartDirect();
			
		   
			LoginPage LG=new LoginPage(driver);
			ShoppingCartPage SC=new ShoppingCartPage(driver);
			Thread.sleep(3000);
		//	SC.setShoppingCart_Button();
		   // SC.setViewCartOption();
		    
	}                                  //#product-product > div.alert.alert-success.alert-dismissible > a:nth-child(2)
	
		@Test
	public void ShoppingCartTest_006() throws InterruptedException {
			AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			//Thread.sleep(3000);
		//	Thread.sleep(8000);
			ATC.setAddToCartSearchedProduct();
		//	Thread.sleep(3000);
		//	Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShoppingCart_Link_SeacrhProduct();
		//	Thread.sleep(3000);
			//Thread.sleep(3000);
	    }
	/*
	@Test
	public void ShoppingCartTest_007()throws InterruptedException { 
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
		//	Thread.sleep(3000);
			
		//	SC.setShopCartIMGsearchProduct();
			//Thread.sleep(3000);
		
		//	ATC.setAddToCartSearchedProduct();
			//Thread.sleep(3000);
			//Thread.sleep(3000);
			//Thread.sleep(3000);
		//	SC.setShoppingCart_Link_SeacrhProduct();
			}
	
	@Test
	public void ShoppingCartTest_008()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
		//	Thread.sleep(3000);
		//	Thread.sleep(3000);
		//	ATC.setAddToCartSearchedProduct();
		//	Thread.sleep(3000);
		//	Thread.sleep(3000);
		//	Thread.sleep(3000);
		//	SC.setShoppingCart_Link_SeacrhProduct();
	
	}
	
	
	@Test
	public void ShoppingCartTest_009()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			//Thread.sleep(3000);
			//Thread.sleep(3000);
			//Thread.sleep(3000);
		//	SC.setShoppingCart_Link_SeacrhProduct();

	}
	
	
	@Test
	public void ShoppingCartTest_010() throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			
			ATC.setAddToCartSearchedProduct();
		//	SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	
	@Test
	public void ShoppingCartTest_011()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			//SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	@Test
	public void ShoppingCartTest_012()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			Thread.sleep(3000);
			LP.setSearchBtn();
			
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			
			ATC.setAddToCartSearchedProduct();
	//		SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	@Test
	public void ShoppingCartTest_013() throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
	//		SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	@Test
	public void ShoppingCartTest_014()throws InterruptedException {
		
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			
			ATC.setAddToCartSearchedProduct();
		//	SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	
	@Test
	public void ShoppingCartTest_015()throws InterruptedException {
		
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			
			ATC.setAddToCartSearchedProduct();
		//	SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	
	@Test
	public void ShoppingCartTest_016()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			
			Thread.sleep(3000);			
			LP.setSearchBtn();
			
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
		//	SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	
	@Test
	public void ShoppingCartTest_017()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
		   LoginPage LP=new LoginPage(driver);
		   ShoppingCartPage SC=new ShoppingCartPage(driver);
		   driver.findElement(By.cssSelector("#search > input")).clear();
		   LP.setSearchBox("iMac");
		   LP.setSearchBtn();
		   Thread.sleep(3000);
		   SC.setShopCartIMGsearchProduct();
		   Thread.sleep(3000);
		 //Thread.sleep(3000);
		   ATC.setAddToCartSearchedProduct();
		//   SC.setShoppingCart_Link_SeacrhProduct();
		   }
	
	@Test
	public void ShoppingCartTest_018() throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			Thread.sleep(3000);
			LP.setSearchBtn();
			Thread.sleep(3000);
			
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
		//	SC.setShoppingCart_Link_SeacrhProduct();
			}
	
	
	//
	
	@Test
	public void ShoppingCartTest_019() throws InterruptedException{
		
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			
		//	Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
		
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			//SC.setShoppingCart_Link_SeacrhProduct();	
			
	}
	
	
	
	@Test
	public void ShoppingCartTest_020() throws InterruptedException{
		
		  LoginPage LP=new LoginPage(driver);
		  driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
	}
	
	
	@Test
	public void ShoppingCartTest_021()throws InterruptedException {
		 
		LoginPage LP=new LoginPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
	}
	
	@Test
	public void ShoppingCartTest_022()throws InterruptedException {
		
		  LoginPage LP=new LoginPage(driver);
		  driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
	}
	
	@Test
	public void ShoppingCartTest_023()throws InterruptedException {
		
		  LoginPage LP=new LoginPage(driver);
		  driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
	}
	
	@Test
	public void ShoppingCartTest_024()throws InterruptedException {
		
		  LoginPage LP=new LoginPage(driver);
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
	}
	
	
	@Test
	public void ShoppingCartTest_025()throws InterruptedException {
		
		AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
	    ShoppingCartPage SC=new ShoppingCartPage(driver);
	    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			Thread.sleep(3000);
			SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	
	@Test
	public void ShoppingCartTest_026()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
			LoginPage LP=new LoginPage(driver);
		    ShoppingCartPage SC=new ShoppingCartPage(driver);
		    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			Thread.sleep(3000);
			SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	
	@Test
	public void ShoppingCartTest_027()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
	    ShoppingCartPage SC=new ShoppingCartPage(driver);
	    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
		//	Thread.sleep(3000);
		//	Thread.sleep(3000);
		//	SC.setShopCartIMGsearchProduct();
		//	ATC.setAddToCartSearchedProduct();
		//	SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	@Test
	public void ShoppingCartTest_028()throws InterruptedException {
		
		AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
	    ShoppingCartPage SC=new ShoppingCartPage(driver);
	    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			Thread.sleep(3000);
		//	SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	@Test
	public void ShoppingCartTest_029()throws InterruptedException {
		AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
	    ShoppingCartPage SC=new ShoppingCartPage(driver);
	    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			Thread.sleep(3000);
			SC.setShoppingCart_Link_SeacrhProduct();
	}
	
	@Test
	public void ShoppingCartTest_030()throws InterruptedException {
		
		AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
	    ShoppingCartPage SC=new ShoppingCartPage(driver);
	    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
			Thread.sleep(3000);
			SC.setShoppingCart_Link_SeacrhProduct();
	}
	

	@Test
	public void ShoppingCartTest_031()throws InterruptedException {
		
		AddToCartPage ATC=new AddToCartPage(driver);
		LoginPage LP=new LoginPage(driver);
	    ShoppingCartPage SC=new ShoppingCartPage(driver);
	    driver.findElement(By.cssSelector("#search > input")).clear();
			LP.setSearchBox("iMac");
			LP.setSearchBtn();
			Thread.sleep(3000);
			SC.setShopCartIMGsearchProduct();
			Thread.sleep(3000);
			Thread.sleep(3000);
			ATC.setAddToCartSearchedProduct();
		//	Thread.sleep(3000);
		//	SC.setShoppingCart_Link_SeacrhProduct();
	}


	@Test
	public void ShoppingCartTest_032()throws InterruptedException {
		
		  LoginPage LP=new LoginPage(driver);
			
	}
	
	@Test
	public void ShoppingCartTest_033()throws InterruptedException {
		
		  LoginPage LP=new LoginPage(driver);
			
	}
	
	

	

	
	
	
	
	//*/
	
	
	
	
	
	
	
	
	}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

