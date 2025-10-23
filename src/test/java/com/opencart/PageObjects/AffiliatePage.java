package com.opencart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

public class AffiliatePage extends BaseClass {


	public AffiliatePage(WebDriver rdriver) {
		 driver=rdriver;
	      PageFactory.initElements(rdriver,this);
	}









	public void setRegForAffiliateAcc() {
	WebElement AffiliateLink=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/ul[3]/li[1]/a[1]"));
	AffiliateLink.click();
	}
	
		
	
	
		
	public void setAffiliateCompany(String Company) {
		 	     
		WebElement AffiliateCompany=driver.findElement(By.id("input-company"));
	AffiliateCompany.sendKeys(Company);
			
	}
		
		
	public void setAffiliateWebsite(String Website) {
	WebElement AffiliateWebsite=driver.findElement(By.id("input-website"));
	AffiliateWebsite.sendKeys(Website);			
	}		
		
		
	public void setAffiliateTax(String Tax) {
	WebElement AffiliateTax=driver.findElement(By.id("input-tax"));
	AffiliateTax.sendKeys(Tax);	
				
	}			
		
		
    public void setAffiliateChequePayee() {
    	WebElement AffiliateChequePayee=driver.findElement(By.id("input-cheque"));
	AffiliateChequePayee.click();				
     }							
							
							
	public void setAffiliateChequeRadio() {
	WebElement AffiliateCheque=driver.findElement(By.cssSelector("input[value='cheque']"));
	AffiliateCheque.click();	
						
	}
							
							
	public void setAffiliatePayPalRadio() {
	WebElement AffiliatePayPal=driver.findElement(By.cssSelector("input[value='paypal']"));
	AffiliatePayPal.click();
						
	}
							
								
	public void setAffiliateBankTransferRadio() {
	WebElement AffiliateBankTransferRadio=driver.findElement(By.cssSelector("[value='']"));
	AffiliateBankTransferRadio.click();
									
	}
							
							
							
    public void setAffiliateAgreeCheckBx() {//#content > form > div > div > input[type=checkbox]:nth-child(2)    a[class='agree'] b
    WebElement AffiliateAgreeCheckBx=driver.findElement(By.id("a[class='agree'] b"));
    AffiliateAgreeCheckBx.click();	///html/body/div[2]/div/div/form/div/div/input[1]
				
}
	
    
final Actions action=new Actions(driver);
	 public void setAffiliateAboutUsLink()
	 {               //#content > form > div > div > input[type=checkbox]:nth-child(2)
	 WebElement AffiliateAboutUsLink=driver.findElement(By.cssSelector("#content > form > div > div > input[type=checkbox]:nth-child(2)"));
	 action.moveToElement(AffiliateAboutUsLink).click().build().perform();   								
	 }
						
												
	 public void setAffiliateContinueBtn() {
	WebElement AffiliateContinueBtn=driver.findElement(By.cssSelector("input[value='Continue']"));
	AffiliateContinueBtn.click();	
	
	 }


     }
