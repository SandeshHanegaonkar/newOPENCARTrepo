package com.opencart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.opencart.TestCases.BaseClass;

public class SpecialOffersPage extends BaseClass{

	@FindBy(xpath="//a[normalize-space()='Specials']")
	WebElement SpecialsFooterLink;
	public void setSpecialsFooterLink() {SpecialsFooterLink.click();}	
	
	
	
	
	@FindBy(xpath="//a[normalize-space()='Special Offers']")
	WebElement SpecialOffersLink;
	public void setSpecialOffersLink() {SpecialOffersLink.click();}
	
	
	
	
	
	public void setListViewSpecial() {
    	WebElement ListViewSpecial=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/button[1]/i[1]"));
	    ListViewSpecial.click();
	
	     }
			
	
	public void setGridViewSpecial() {
	WebElement setGridViewSpecial=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/button[2]/i[1]"));		
	setGridViewSpecial.click();
	      
	     }
	
			//WebElement GridView=driver.findElement(By.xpath(""));
	
	
	
			public void setAddToCartSpecial() {
	WebElement AddToCartSpecial=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/button[1]/span[1]"));
	AddToCartSpecial.click();
	      }
			
			
			
			
			public void setProductCompareLink0Special() {
	WebElement ProductCompareLink0Special=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/a[1]"));
	ProductCompareLink0Special.click();
	       }
			
			
			
			
			public void setCompareThisProductBtnSpecial() {
	WebElement CompareThisProductBtnSpecial=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/button[3]"));
	CompareThisProductBtnSpecial.click();
			}
			
		
			
			
			public void setAddToWishListSpecial() {
	WebElement AddToWishListSpecial=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/button[2]/i[1]"));
	AddToWishListSpecial.click();
	
	           }
		
			
			
			
			public void setSortByDropDownSpecial() {		
	WebElement SortByDropDownSpecial=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/div[1]/div[3]/div[1]/select[1]"));
	SortByDropDownSpecial.click();
	               
			}
	

}
