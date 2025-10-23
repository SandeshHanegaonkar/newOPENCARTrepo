package com.opencart.PageObjects;

  import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

    public class ShoppingCartPage extends BaseClass {
   // #product-list > div > div > div.image > a > img
	//#product-list > div > div > div.image > a > img  img[title='iMac']
	@FindBy(css="#product-list > div > div > div.image > a > img")  //iMac']  //#content > div:nth-child(8) > div > div > div.image > a > img
	WebElement ShopCartIMGsearchProduct;
		//div[id='alert'] a:nth-child(2)
	@FindBy(css="#cart > ul > li:nth-child(2) > div > p > a:nth-child(1) > strong")
	WebElement ViewCartOption;//#cart-total
	////img[@title='iMac']
	
	@FindBy(css="#top > div > div.nav.float-end > ul > li:nth-child(4) > a > span")
	WebElement ShoppingCart_Button;
	
	
	
	
	@FindBy(css="div[id='product-search'] a:nth-child(2)")
	WebElement ShoppingCart_Link_Direct;  
	
    @FindBy(css="div[id='alert'] a:nth-child(2)")
	WebElement ShoppingCart_Link_SeacrhProduct;
 
    @FindBy(css="#content > div.row > div:nth-child(1) > div > div.button-group > button:nth-child(1) > i")
  	WebElement ShoppingCart_Link_FeacturedProduct;
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
	final Actions action=new Actions(driver);
	public void setShopCartIMGsearchProduct(){
		action.moveToElement(ShopCartIMGsearchProduct).click().build().perform();
		//ShopCartIMGsearchProduct.click();   #search > input
		}
	 @FindBy(css="div[class='alert alert-success alert-dismissible'] a:nth-child(2)")///html[1]/body[1]/div[2]/div[1]/a[2]
		WebElement ShoppingCart_Link_MACDextop;
	
	 
	 //#common-home > div.alert.alert-success.alert-dismissible > a:nth-child(3)
	 @FindBy(css="#common-home > div.alert.alert-success.alert-dismissible > a:nth-child(3)")///html[1]/body[1]/div[2]/div[1]/a[2]
		WebElement ShoppingCart_Link_FeaturedProduct;
	              //ShoppingCart_Link_FeaturedProduct
	 
	 
	 
	 
	public void setShoppingCart_Button(){ShoppingCart_Button.click();}
	
	public void setShoppingCart_Link_SeacrhProduct(){ShoppingCart_Link_SeacrhProduct.click();}
	
	
	public ShoppingCartPage(WebDriver rdriver) {
		 driver=rdriver;
	      PageFactory.initElements(rdriver,this);
	}


	public void setShoppingCart_Link_Direct() {ShoppingCart_Link_Direct.click();};
	
	
	public void setViewCartOption() {ViewCartOption.click();};
	
	
	
	public void setShoppingCart_Link_MACDextop() {ShoppingCart_Link_MACDextop.click();};
	
	
	final Actions actionFP=new Actions(driver);
public void  setShoppingCart_Link_FeaturedProduct() {actionFP.moveToElement(ShoppingCart_Link_FeaturedProduct).click().build().perform();}
	/*	final Actions action=new Actions(driver);
	public void setShopCartIMGsearchProduct(){
		action.moveToElement(ShopCartIMGsearchProduct).click().build().perform();
		//ShopCartIMGsearchProduct.click();   #search > input
		}*/
	
	
	
}
