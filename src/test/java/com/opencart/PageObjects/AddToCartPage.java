package com.opencart.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;
 public class AddToCartPage extends BaseClass {

	
	
	
	@FindBy(xpath="//button[@id='button-cart']")       
	WebElement AddToCartSearchedProduct;
	
	//div[id='alert'] a:nth-child(2)
	@FindBy(css="div[id='alert'] a:nth-child(2)")//div[id='alert'] a:nth-child(2)
	WebElement ShoppingCart_Link_SearchedProduct;
	
	

	@FindBy(css="#content > div.table-responsive > table > tbody > tr > td:nth-child(6) > button")
	WebElement AddToCartSearchedProductWishList;
	
	
	//#product-list > div > div > div.content > form > div > button:nth-child(1) > i
	//#product-list > div > div > div.content > form > div > button:nth-child(1) > i
	@FindBy(css="#product-list > div > div > div.content > form > div > button:nth-child(1) > i")
	WebElement AddToCartDirect;
	
	
    @FindBy(css="#content > div:nth-child(3) > div > div > div:nth-child(2) > div.button-group > button:nth-child(1) > span")
	WebElement AddToCartDextop;
	

	@FindBy(css="#content > div.row > div:nth-child(1) > div > div.button-group > button:nth-child(1) > i")
	WebElement AddToCartFeaturedProduct ;
		
	@FindBy(css="#content > table > tbody:nth-child(3) > tr > td:nth-child(2) > input")
	WebElement AddToCartProductComparison ;
	
	
	
	@FindBy(css="button[class='btn btn-default'] i[class='fa fa-heart']")
	WebElement AddToWishListSearchedProduct ;
	
	
	@FindBy(css="button[type='button'][data-toggle='tooltip'][onclick=\"wishlist.add('43');\"]")
	WebElement AddToWishListFeturedProduct ;
	
	
	
	
	@FindBy(css="a[id='wishlist-total'] span[class='hidden-xs hidden-sm hidden-md']")
	WebElement WishListHeader ;
	
	@FindBy(css="#content > div.row > div:nth-child(1) > div > div.button-group > button:nth-child(2) > i")
	WebElement WishListFeature ;
	
	
	@FindBy(css="button[type='button'] i[class='fa fa-heart']")
	WebElement AddToWishListDextop ;
	
	
	@FindBy(css="div[class='alert alert-success alert-dismissible'] a:nth-child(2)")
	WebElement AddToWishListDextop_Link ;
	
	
	@FindBy(css="body > div:nth-child(4) > div:nth-child(1) > a:nth-child(3)")
	WebElement AddToWishListFeature_Link ;
	
	
	@FindBy(css="body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)")
	WebElement AddToWishListDirect_Link ;
	
	public AddToCartPage(WebDriver rdriver) {
		  driver = rdriver;
	      PageFactory.initElements(rdriver,this);
	}

	
	
	
	
	

	final Actions action1=new  Actions(driver);
	public void setAddToCartSearchedProduct() throws InterruptedException {
		action1.moveToElement(AddToCartSearchedProduct).click().build().perform();
		
		}
	
	public void setAddToCartSearchedProducts() throws InterruptedException {
		Thread.sleep(3000);
		AddToCartSearchedProduct.click();}
	final Actions action=new  Actions(driver);
	public void setAddToCartSearchedProductWishList() {
	action.moveToElement(AddToCartSearchedProductWishList).click().build().perform();}
	
	
	
	final Actions actionD=new  Actions(driver);
	public void setAddToCartDirect() {actionD.moveToElement(AddToCartDirect).click().build().perform();}
	
	
	
	
	public void setAddToCartDextop() {AddToCartDextop.click();}
	
	public void setAddToCartFeaturedProduct() {AddToCartFeaturedProduct.click();}
	
	public void setAddToCartProductComparison() {AddToCartProductComparison.click();}
	
	
	
	public void setWishListheader() {WishListHeader.click();}

	public void setAddToWishListSearchedProduct() {AddToWishListSearchedProduct.click();}
	
	public void setAddToWishListFeturedProduct() {AddToWishListFeturedProduct.click();}
	
	public void setWishListFeature_Link() {AddToWishListFeature_Link.click();}
	
	public void  setAddToWishListDextop() {AddToWishListDextop.click();}
	
	public void  setAddToWishListDextop_Link() {AddToWishListDextop_Link.click();}
	
	public void  setAddToWishListDirect_Link() {AddToWishListDirect_Link.click();}
	
	
	public void  setShoppingCart_Link_SearchedProduct() {ShoppingCart_Link_SearchedProduct.click();}
	
	
	
}
     
