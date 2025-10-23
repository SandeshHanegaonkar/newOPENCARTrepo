package com.opencart.TestCases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;
import com.opencart.PageObjects.RegistrationPage;

public class TS_SearchTestCases_005 extends BaseClass {
	
	
	
	 @Test
	 public  void SearchTest001() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	
	 
	 @Test
	 public  void SearchTest002() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("Fitbit");
			LG.setSearchBtn();	 
	 }

	 @Test
	 public  void SearchTest003() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			//LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 @Test
	 public  void SearchTest004() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
		    LG.setMyAccount();
		    LG.setLoginopt();
		 
		 
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 @Test
	 public  void SearchTest005() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("Mac");
			LG.setSearchBtn();	 
	 }

	 @Test
	 public  void SearchTest006() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
		   // LG.setSearchBtn();
		//	LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 @Test
	 public  void SearchTest007() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
		    LG.setSearchBtn();
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 
	 @Test
	 public  void SearchTest008() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
		        LG.setSearchBtn();
			 	LG.setSearchBox("iLife");
				LG.setSearchBtn();	
	 }

	 
	 @Test
	 public  void SearchTest009() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
		        LG.setSearchBtn();
				LG.setSearchBox("iMac");
				LG.setSearchBtn();	
				LG.setSearchBox("pc");
				LG.setSearchBtn();
				
				
	 }

	 
	 @Test
	 public  void SearchTest010() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	
			/*1. Don't enter anything into the 'Search' text box field 
			2. Click on the button having search icon 
			3. Enter any Product Name into the 'Search Criteria' text box field - <Refer Test Data>
			4. Select the Parent category of the given Product Name into 'Category' dropdown field - <Refer Test Data>
			5. Click on 'Search' button (Validate ER-1)                      #input-sort
			6. Select 'Search in subcategories' checkbox field               input[value='1'][name='sub_category']
			7. Click on 'Search' button (Validate ER-2)                      #button-search
			*/
	
	 }

	        @Test
	        public  void SearchTest011() throws IOException, InterruptedException{	
	    	 LoginPage LG=new LoginPage(driver); 
		 	// RegistrationPage RP=new RegistrationPage(driver);
		 
			LG.setSearchBox("iMac");
			LG.setSearchBtn();
			//img[title='iMac']
			
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();
			
			
		}

	 
        	 @Test
	        public  void SearchTest012() throws IOException, InterruptedException{	
	    	 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 
	 @Test
	 public  void SearchTest013() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			 HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	
			HeaderFooter.setCompareThisProductSearchedProduct();
			HeaderFooter.SetProductName();
			
			
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	
			HeaderFooter.setCompareThisProductSearchedProduct();
			HeaderFooter.SetProductComparisonSearchedProduct();
			
			
			
			
	 }

	 
	 @Test
	 public  void SearchTest014() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
		    HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
			LG.setSearchBox("Mac");
			LG.setSearchBtn();
			HeaderFooter.setSortByDropDown();
	 }

	 
	 @Test
	 public  void SearchTest015() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 
	 @Test
	 public  void SearchTest016() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 
	 @Test
	 public  void SearchTest017() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
		 HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	
			HeaderFooter.setFSiteMap();
			LG.setSearchBtn();
			
	 }

	 
	 @Test
	 public  void SearchTest018() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 
	 @Test
	 public  void SearchTest019() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 
	 @Test
	 public  void SearchTest020() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
		 HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	
			String PageHeading=driver.getTitle();
			String PageURL=driver.getCurrentUrl() ;
					//String PageTitle=driver.get	//PageHeading?
			if(driver.getTitle().equals("Search Page")) {}else {}
	 }

	 
	 @Test
	 public  void SearchTest021() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }

	 
	 
	 @Test
	 public  void SearchTest022() throws IOException, InterruptedException{	
		 LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			
			LG.setSearchBox("iMac");
			LG.setSearchBtn();	 
	 }


}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

