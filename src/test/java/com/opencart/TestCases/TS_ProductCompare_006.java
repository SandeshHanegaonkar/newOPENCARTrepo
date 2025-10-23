package com.opencart.TestCases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.opencart.PageObjects.HeaderFooterMenuOptionsPage;
import com.opencart.PageObjects.LoginPage;

public class TS_ProductCompare_006 extends BaseClass{


@Test
public void ProductComparTest_001() throws InterruptedException {
		
HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		  
LoginPage LG=new LoginPage(driver); 
// RegistrationPage RP=new RegistrationPage(driver);
			
LG.setSearchBox("iMac");
LG.setSearchBtn();
HeaderFooter.setListIMG();
Thread.sleep(3000);
Thread.sleep(3000);
HeaderFooter.setCompareThisProductSearchedProduct();
Thread.sleep(3000);
HeaderFooter.SetProductComparisonSearchedProduct();
//	.fa.fa-exchange    button[class='btn btn-default'] i[class='fa fa-exchange']
//a[href='http://localhost/opencart/upload/index.php?route=product/compare']
//a[href='http://localhost/opencart/upload/index.php?route=product/compare']
//.fa.fa-exchange                          id attribute is not available for this element
//button[class='btn btn-default'] i[class='fa fa-exchange']
	}/*1. Enter any existing Product name into the Search text box field - <Refer Test Data>
2. Click on the button having search icon
3. Click on the Product displayed in the Search results
4. Hover the mouse cursor on 'Compare this Product' option from the displayed Product Display Page (Validate ER-1)
4. Select 'Compare this Product' option  (Validate ER-2)
5. Click on 'product comparision' link from the displayed success message (Validate ER-3)*/
	
	
	
	@Test
	public void ProductComparTest_002() throws InterruptedException {
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		//HeaderFooter.seThread.sleep(3000);
        Thread.sleep(3000);
        Thread.sleep(3000);
		HeaderFooter.setListVIEW();
		 Thread.sleep(3000);
	        Thread.sleep(3000);
		HeaderFooter.setCompareThisProductListGridView();
		 Thread.sleep(3000);
	        Thread.sleep(3000);
		HeaderFooter.SetProductComparisonListView();
	/*	1. Enter any existing Product name into the Search text box field - <Refer Test Data>
		2. Click on the button having search icon
		3. Select to view the search results in 'List' view
		4. Hover the mouse cursor on 'Compare this Product' option available on the Product that is displayed in the Search Results (Validate ER-1)
		5. Select 'Compare this Product' option  (Validate ER-2)
		6. Click on 'product comparision' link from the displayed success message (Validate ER-3)
		 //compareThisProduct                    button[type='button'][data-toggle='tooltip'][onclick="compare.add('41');"]
		//compareThisProduct ListView              .fa.fa-exchange
		//                                         .fa.fa-exchange

*/
	}
	
	
	
	
	@Test
	public void ProductComparTest_003() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");
		LG.setSearchBtn();                      
		//HeaderFooter.setGridBtn();
		 Thread.sleep(3000);
	        Thread.sleep(3000);
		HeaderFooter.setCompareThisProductListGridView();//list body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
	//	HeaderFooter.SetProductComparisonGridView();
		//.setProductComparisonListGridView();//Gridview         body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
				
		/*1. Enter any existing Product name into the Search text box field - <Refer Test Data>
2. Click on the button having search icon
3. Select to view the search results in 'Grid' view
4. Hover the mouse cursor on 'Compare this Product' option available on the Product that is displayed in the Search Results (Validate ER-1)
5. Select 'Compare this Product' option  (Validate ER-2)
6. Click on 'product comparision' link from the displayed success message (Validate ER-3)*/
		
	}
	
	
	@Test
	public void ProductComparTest_004() throws InterruptedException {
		
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		
		HeaderFooter.setDextopnavTo();
		HeaderFooter.setShowAllDextopnavTo();
		HeaderFooter.setCompareThisProductDextop();
		HeaderFooter.SetProductComparisonDextop();
		//div[id='content'] div:nth-child(1) div:nth-child(1) div:nth-child(2) div:nth-child(2) button:nth-child(3) i:nth-child(1)
		//HeaderFooter.setCompareThisProductLink();		
		//HeaderFooter.SetProductComparisonListView();
		
		
	/*	1. Hover the mouse on any Menu say 'Desktops' and select 'Show All Desktops' option 
2. In the displayed 'Desktops' category page, select 'List' View option
3. Hover the mouse cursor on 'Compare this Product' option available on the Product that is displayed in the Product Category page (Validate ER-1)
5. Select 'Compare this Product' option  (Validate ER-2)
6. Click on 'product comparision' link from the displayed success message (Validate ER-3)*/
	
	}
	
	
	
	
	@Test
	public void ProductComparTest_005() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		//LG.setSearchBox("iMac");
	//	LG.setSearchBtn();
		HeaderFooter.setDextopnavTo();
		HeaderFooter.setShowAllDextopnavTo();
		Thread.sleep(3000);
		HeaderFooter.setGridViewBtnDextop();
        HeaderFooter.setCompareThisProductDextop();
		HeaderFooter.SetProductComparisonDextop();
		
		
		/*1. Hover the mouse on any Menu say 'Desktops' and select 'Show All Desktops' option 
2. In the displayed 'Desktops' category page, select 'Grid' View option
3. Hover the mouse cursor on 'Compare this Product' option available on the Product that is displayed in the Product Category page (Validate ER-1)
5. Select 'Compare this Product' option  (Validate ER-2)
6. Click on 'product comparision' link from the displayed success message (Validate ER-3)*/
	}
	

	
	@Test
	public void ProductComparTest_006() {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	 // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setListIMG();
	//	HeaderFooter.SetProductComparisonSearchedProduct();
		//HeaderFooter.SetProductComparisonSearchedProduct();
/*	  1. Enter any existing Product name into the Search text box field - <Refer Test Data>
        2. Click on the button having search icon
        3. Click on the Product displayed in the Search results
        4. Hover the mouse cursor on 'Compare this Product' option from the Related Products section of Product Display Page (Validate ER-1)
        5. Select 'Compare this Product' option  (Validate ER-2)
        6. Click on 'product comparision' link from the displayed success message (Validate ER-3)*/
	}
	
	
	@Test
	public void ProductComparTest_007() {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);	
		LoginPage LG=new LoginPage(driver); 
	
		// RegistrationPage RP=new RegistrationPage(driver);
	//	HeaderFooter.setCompareThisProductDextopHomePage();
		//HeaderFooter.SetProductComparisonSearchedProduct();
	/*	1.Hover the mouse cursor on 'Compare this Product' option from one of the Product displayed in the Featured section of Home Page (Validate ER-1)
    2. Select 'Compare this Product' option  (Validate ER-2)
    3. Click on 'product comparision' link from the displayed success message (Validate ER-3)*/
		
	
}
	
	
	
	
	@Test
	public void ProductComparTest_008() {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
			
		//HeaderFooter.SetProductComparison0OR1Link();
	/*	. Enter any existing Product name into the Search text box field - <Refer Test Data>
2. Click on the button having search icon
3. Click on 'Product Compare' link displayed in the Search Results page (Validate ER-1)*/


	}
	
	
	
	@Test
	public void ProductComparTest_009() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		HeaderFooter.setDextopnavTo();
		Thread.sleep(3000);
		HeaderFooter.setShowAllDextopnavTo();
		Thread.sleep(2000);
		Thread.sleep(2000);
		HeaderFooter.SetProductComparison0OR1Link();
		
		
		/*1. Don't enter anything into the 'Search' text box field 
2. Click on the button having search icon 
3. Enter any Product Name into the 'Search Criteria' text box field - <Refer Test Data>
4. Select the correct category of the given Product Name into 'Category' dropdown field - <Refer Test Data>
5. Click on 'Search' button (Validate ER-1)
6. Select a wrong category in tthe 'Category' dropdown field - - <Refer Test Data>
7. Click on 'Search' button (Validate ER-2)*/

		
	}
	
	
	
	@Test
	public void ProductComparTest_010() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	    // RegistrationPage RP=new RegistrationPage(driver);
		HeaderFooter.setDextopnavTo();
		Thread.sleep(3000);
	    Thread.sleep(3000);
		HeaderFooter.setShowAllDextopnavTo();
	    Thread.sleep(3000);
	    Thread.sleep(3000);
		HeaderFooter.SetProductComparisonDextop();                                       //.SetProductComparison0OR1Link();	
    	//	#compare-total		
	}
	
	
	
	@Test
	public void ProductComparTest_011() throws InterruptedException {
		
	HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
	HeaderFooter.setDextopnavTo();
	Thread.sleep(2000);
	Thread.sleep(2000);
	HeaderFooter.setShowAllDextopnavTo();
	Thread.sleep(2000);
	Thread.sleep(2000);
	HeaderFooter.SetProductComparison0OR1Link();
	Thread.sleep(2000);
	Thread.sleep(2000);
//	HeaderFooter.SetProductComparisonContinueBtn()
	//	#compare-total		

		
	}
	
	
	
	@Test
	public void ProductComparTest_012() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		HeaderFooter.setDextopnavTo();
		HeaderFooter.setShowAllDextopnavTo();
		HeaderFooter.SetProductComparison0OR1Link();	
    	//breadcrumb step 
	}
	
	@Test
	public void ProductComparTest_013() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setListIMG();
		HeaderFooter.setCompareThisProductSearchedProduct();	
		Thread.sleep(3000);
		Thread.sleep(3000);
		HeaderFooter.SetProductComparisonSearchedProduct();
		/*
		 * 1. Enter any existing Product name into the Search text box field - <Refer Test Data>
         2. Click on the button having search icon
         3. Click on the Product displayed in the Search results
         4. Select 'Compare this Product' option from the displayed Product Display Page (Validate ER-1)
       5. Click on the 'Product Name' link in the displayed success message (Validate ER-2)
6. Click on the 'Product Comparison' link in the displayed success message (Validate ER-3)*/
		
	}
	
	
	@Test
	public void ProductComparTest_014() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");//step-1
		LG.setSearchBtn();//step-2
		HeaderFooter.setListIMG();//step-3
		HeaderFooter.setCompareThisProductSearchedProduct();//step-4
	//	HeaderFooter.SetProductComparisonSearchedProduct();
	}
	//step-5
	
	
		
	//step-6   Remaining
		
/*Validate the 'Product Comparison' page  when only one producted is added to the page for comparison 
1. Enter any existing Product name into the Search text box field - <Refer Test Data>
2. Click on the button having search icon
3. Click on the Product displayed in the Search results
4. Select 'Compare this Product' option from the displayed Product Display Page 
5. Click on the 'Product Comparison' link in the displayed success message
6. Check the 'Product Comparison' page having one product added to the page for comparison (Validate ER-1)*/
	

	
	
		@Test
	public void ProductComparTest_015() throws InterruptedException {
		
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		Thread.sleep(3000);
		Thread.sleep(3000);
	    HeaderFooter.setCompareThisProductDirect();
	/*	Thread.sleep(3000);
		Thread.sleep(3000);
		HeaderFooter.SetProductComparisonDirect();
		
		Validate the 'Product Comparison' page 
		when only two products are added to the page for comparison
		 * 
		 * 
		 *1. Enter any existing Product name into the Search text box field - <Refer Test Data>
2. Click on the button having search icon
3. Select 'Compare this Product'option on the Product that is displayed in the search results
4. Enter any other existing Product name into the Search text box field - <Refer Test Data>
5. Click on the button having search icon
6. Select 'Compare this Product' option on the Product that is displayed in the search results
7. Click on the 'Product Comparison' link in the displayed success message
8. Check the 'Product Comparison' page having two products added to the page for comparison (Validate ER-1)*/
	
		}
	
	
	@Test
	public void ProductComparTest_016() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");
		Thread.sleep(3000);
		Thread.sleep(3000);
		LG.setSearchBtn();
		Thread.sleep(3000);
		HeaderFooter.setCompareThisProductDirect();
		Thread.sleep(3000);
		//LG.setSearchBox("iMac");
		Thread.sleep(3000);
		LG.setSearchBtn();//.fa.fa-exchange
		Thread.sleep(3000);
		HeaderFooter.setCompareThisProductDirect();
		Thread.sleep(3000);
	  HeaderFooter.SetProductComparisonDirect();
	}
		/*                   //body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
		 *Validate the 'Product Comparison' page 
		 *when the same product is added twice to the page for comparison 
		 * 
		 * 
		 * 1. Enter any existing Product name into the Search text box field - <Refer Test Data>
2. Click on the button having search icon
3. Select 'Compare this Product'option on the Product that is displayed in the search results
4. Enter the same Product name into the Search text box field - <Refer Test Data>
5. Click on the button having search icon
6. Select 'Compare this Product' option on the Product that is displayed in the search results
7. Click on the 'Product Comparison' link in the displayed success message
8. Check the 'Product Comparison' page having the same product added twice to the page for comparison (Validate ER-1)*/
	

	
	@Test
	public void ProductComparTest_017() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		driver.findElement(By.cssSelector("#search > input")).clear();
		
		LG.setSearchBox("iPhone");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		driver.findElement(By.cssSelector("#search > input")).clear();
		
		LG.setSearchBox("MacBook");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		Thread.sleep(3000);
		Thread.sleep(3000);
		HeaderFooter.SetProductComparisonDirect();
	
	}		
	//	HeaderFooter;
		/*
		 
		  Validate the 'Product Comparison' page 
		 when three products are added to the page for comparison


*1. Enter any existing Product name into the Search text box field - <Refer Test Data>
 2. Click on the button having search icon
 3. Select 'Compare this Product'option on the Product that is displayed in the search results
 4. Repeat Steps 1 to 3, three times until three different products are added to the 'Product Comparison' page
 5. Click on the 'Product Comparison' link in the displayed success message
 6. Check the 'Product Comparison' page having three products added to the page for comparison (Validate ER-1)
 */


		
	
	
	
	@Test
	public void ProductComparTest_018() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		driver.findElement(By.cssSelector("#search > input")).clear();
	//	HeaderFooter;
		/*Validate the 'Product Comparison' page 
		 * when four products are added to the page for comparison
		 *
		 * . Enter any existing Product name into the Search text box field - <Refer Test Data>
2. Click on the button having search icon
3. Select 'Compare this Product'option on the Product that is displayed in the search results
4. Repeat Steps 1 to 3, four times until four different products are added to the 'Product Comparison' page
5. Click on the 'Product Comparison' link in the displayed success message
6. Check the 'Product Comparison' page having four products added to the page for comparison (Validate ER-1)*/
		 
	
	}
	
	
	
	@Test
	public void ProductComparTest_019() throws InterruptedException {

		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		Thread.sleep(3000);
		Thread.sleep(3000);
		HeaderFooter.setCompareThisProductDirect();
		
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iPhone");
		LG.setSearchBtn();
		Thread.sleep(3000);
		Thread.sleep(3000);
		HeaderFooter.setCompareThisProductDirect();
		driver.findElement(By.cssSelector("#search > input")).clear();
		Thread.sleep(3000);
	/*	LG.setSearchBox("MacBookAir");
		LG.setSearchBtn();
		Thread.sleep(3000);
		Thread.sleep(3000);
		HeaderFooter.setCompareThisProductDirect();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("#search > input")).clear();
		Thread.sleep(3000);*/
		LG.setSearchBox("MacBook");
		LG.setSearchBtn();
		Thread.sleep(3000);
		Thread.sleep(3000);
		HeaderFooter.setCompareThisProductDirect();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("#search > input")).clear();
		Thread.sleep(3000);
		LG.setSearchBox("MacBookPro");
		LG.setSearchBtn();
	//	Thread.sleep(3000);
	//	Thread.sleep(3000);
	//	HeaderFooter.setCompareThisProductDirect();
	//	Thread.sleep(3000);
	//	Thread.sleep(3000);
	//	HeaderFooter.setCompareThisProductSearchedProduct();
	
		/*1. Press Tab and Enter keys to perform Search operation 
		 * and select several options in the Search page (Validate ER-1)*/
		
	}
	
	
	
	@Test
	public void ProductComparTest_020() throws InterruptedException {
		
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
	   // RegistrationPage RP=new RegistrationPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		//HeaderFooter.SetProductComparisonListView();
		//Add To Cart
		
		//body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
		/* Enter any existing product name into the 'Search' text box field - <Refer Test Data>
2. Click on the button having search icon 
3. Check the Page Heading, Page URL and Page Title of the 'Search' page*/
		
	}
	
	
	
	@Test
	public void ProductComparTest_021() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
	LoginPage LG=new LoginPage(driver); 
	// RegistrationPage RP=new RegistrationPage(driver);
	driver.findElement(By.cssSelector("#search > input")).clear();
	LG.setSearchBox("iMac");
	LG.setSearchBtn();
	HeaderFooter.setCompareThisProductDirect();
//	HeaderFooter.SetProductComparisonListView();
	//Remove Btn
	
	}
	
	
	
	@Test
	public void ProductComparTest_022() throws InterruptedException {
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
			
			LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			driver.findElement(By.cssSelector("#search > input")).clear();
			LG.setSearchBox("iMac");
			Thread.sleep(3000);
			LG.setSearchBtn();
			Thread.sleep(3000);
			HeaderFooter.setCompareThisProductDirect();
		//	HeaderFooter.SetProductComparisonListView();
			//validate or check pageTitle,Heading,URL,etc.
		
	}
	
	
	
	@Test
	public void ProductComparTest_023() throws InterruptedException {
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
		
		LoginPage LG=new LoginPage(driver); 
		// RegistrationPage RP=new RegistrationPage(driver);
		driver.findElement(By.cssSelector("#search > input")).clear();
		LG.setSearchBox("iMac");
		LG.setSearchBtn();
		HeaderFooter.setCompareThisProductDirect();
		HeaderFooter.SetProductComparisonDirect();
	
		/*1. Enter any existing product name into the 'Search' text box field - <Refer Test Data>
2. Click on the button having search icon (Validate ER-1)*/
		
	}
	
	
	
	
	@Test
	public void ProductComparTest_024() throws InterruptedException {
		
		HeaderFooterMenuOptionsPage HeaderFooter=new HeaderFooterMenuOptionsPage(driver);
			
			LoginPage LG=new LoginPage(driver); 
			// RegistrationPage RP=new RegistrationPage(driver);
			driver.findElement(By.cssSelector("#search > input")).clear();
			LG.setSearchBox("iMac");
			LG.setSearchBtn();
			HeaderFooter.setCompareThisProductDirect();
			HeaderFooter.SetProductComparisonDirect();
		
	
		
	}}
	

