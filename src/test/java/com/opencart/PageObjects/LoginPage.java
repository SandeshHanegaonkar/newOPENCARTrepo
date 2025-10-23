package com.opencart.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

public class LoginPage extends BaseClass {
	
	
	
	
	public LoginPage(WebDriver rdriver)  //constructor
    {
		 driver=rdriver;
	      PageFactory.initElements(rdriver,this);

         }
	
	
	
	
	
	
	
	
	
	
	
	public void setLogin(){
		RegistrationPage RP=new RegistrationPage(driver);
		 LoginPage LP=new LoginPage(driver);
		// Thread.sleep(3000);
		 RP.setMyAccount();
		 LP.setLoginopt();
		 LP.setLogEadress("sandip1234sandesh@gmail.com");
		 LP.setLogEpassword("Sandesh123@");
		 LP.setLoginButton();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//#top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > i.fa-solid.fa-caret-down
	 ///html/body/nav/div/div[2]/ul/li[2]/a/span[2]
	//#top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > i.fa-solid.fa-caret-down
	  @FindBy(css="#top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > span")  
	  //            a[aria-expanded='false'] i[class='fa-solid fa-caret-down']
	   WebElement LogmyAccount;	//#top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > i.fa-solid.fa-caret-down
	//#top > div > div.nav.float-end > ul > li:nth-child(2) > div > ul > li:nth-child(2) > a
	 // #form-login > div.text-end > button
	  //  #top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > i.fa-solid.fa-caret-down
	 //body > nav:nth-child(2) > div:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(2) > div:nth-child(1) > ul:nth-child(2) > li:nth-child(2) > a:nth-child(1)
	  @FindBy(css="#top > div > div.nav.float-end > ul > li:nth-child(2) > div > ul > li:nth-child(2) > a")
	   WebElement Loginopt;//   #top > div > div.nav.float-end > ul > li:nth-child(2) > div > ul > li:nth-child(2) > a
	     ////*[@id="top"]/div/div[2]/ul/li[2]/div/ul/li[2]/a
	  ///html/body/div[2]/div/div/div/div[2]/div/form/div[1]/input
	  //#top > div > div.nav.float-end > ul > li:nth-child(2) > div > ul > li:nth-child(2) > a
	  @FindBy(css="#input-email")
	   WebElement LogEadress;//
	 ////*[@id="input-email"]//*[@id="input-email"]
	  @FindBy(css="#input-password")////*[@id="input-password"]
	  //#input-password
	   WebElement LogEpassword;
	  ////*[@id="input-email"]
	  
	  @FindBy(xpath="/html/body/div[2]/div/div/div/div[2]/div/form/div[2]/a")
	   WebElement LogForgotpassword;
	  
	  @FindBy(xpath="//*[@id=\"form-login\"]/div[3]/button")////*[@id="form-login"]/div[3]/button
	   WebElement LoginButton;
	
	  
	  @FindBy(xpath="body > div:nth-child(4) > div:nth-child(2) > div:nth-child(1) > ul:nth-child(2) > li:nth-child(2) > a:nth-child(1));")
	   WebElement Changepassword;
	 
	  @FindBy(id="input-password")
	  WebElement NewPassword;
	 
	  @FindBy(id="input-confirm")
	  WebElement ConfNewPassword;
	 
	  @FindBy(css="input[value='Continue']")
	  WebElement NewPasswordContiueBtn;
	
	  @FindBy(css="div[id='content'] p a")  
	  WebElement LoginPageLink;
	  
	  @FindBy(css="aside[id='column-right'] a:nth-child(1)")  
	  WebElement LoginRightCol;  
	 
	  @FindBy(css=".btn.btn-primary")
	  WebElement LogOutContinueBtn;
	 
	  
	  
	  @FindBy(css="a:nth-child(13)")
	  WebElement LogOutRightCol;
	  
	  @FindBy(css="li[class='dropdown open'] li:nth-child(1) a:nth-child(1)")
	  WebElement MyAccountDrop;
	  
	  @FindBy(id="input-email")
	  WebElement ForgotPasswordEmail;
	 
	  
	  @FindBy(css="input[value='Continue']")
	  WebElement ForgotPasswordContinue;
	  
	  @FindBy(id="input-email")
	  WebElement ForgotPasswordEmailPLH;
	//  input-email ==> place holder  id
	  //input[placeholder='Search']
	  //#search > input
	  @FindBy(css="input[placeholder='Search']")  //#search > input  input[placeholder='Search']     #search > input
	  WebElement SearchBox;   
	  //#search > button > i
	  @FindBy(css=".btn.btn-light.btn-lg")  //.fa-solid.fa-magnifying-glass   #search > span > button > i
	  WebElement SearchBtn;
	  //.btn.btn-light.btn-lg
	  
	  final Actions actionmy1 = new Actions(driver);
	   public void setMyAccount()
	   {
		  // final Actions actionmy = new Actions(driver);
		      actionmy1.moveToElement(LogmyAccount).click().build().perform();   
		  // regmyAccount.click();
	   }
	
	   
	   final Actions Loginoptt = new Actions(driver);
	   public void setLoginopt()
	   {
		   Loginoptt.moveToElement(Loginopt).click().build().perform();
		   // Loginopt.click();
	   }

	
	   public void setLogEadress(String fname)
	   {
		   LogEadress.sendKeys(fname);
	   }


	   public void setLogEpassword(String fname)
	   {
		   LogEpassword.sendKeys(fname);
	   }

	   public void setLogForgotpassword()
	   {
		   LogForgotpassword.click();
	   }
	
	   
	  	   public void setLoginButton()
	   {
		   LoginButton.click();;
	   }
	
	 	 //#top-links > ul > li.dropdown.open > ul > li:nth-child(5) > a
	 @FindBy(css=("#top-links > ul > li.dropdown.open > ul > li:nth-child(5) > a"))   
	  WebElement LogOutDropDown ;
	 //#top-links > ul > li.dropdown.open > ul > li:nth-child(5) > a 
	 //#top-links > ul > li.dropdown.open > ul > li:nth-child(5) > a
	 public void setLogOutDropDown()
	   {
		  LogOutDropDown.click();
	   }

	///html/body/div[2]/div/div/div/div[2]/div/form/div[1]/input
	 
	  
	 public void setChangepassword()
	   {
		
		   Changepassword.click();
	   }
	   
	 public void setNewPassword()
	   {
		
		   NewPassword.sendKeys();
	   }	   
	
	 public void setConfNewPassword()
	 {
		 
		 ConfNewPassword.sendKeys();
	 }
	 
	 
	 
	 
	 public void setNewPasswordContiueBtn()
	   {
		
		 NewPasswordContiueBtn.click();
	   }
	 
	 
	 
	 public void setLoginPageLink()
	   {
		
		 LoginPageLink.click();
	   }
	
	 public void setLoginRightCol()
	   {
		
		 LoginRightCol.click();
	   }
	 
	 
	 public void setLogOutContinueBtn() 
	   {
		
		 LogOutContinueBtn.click();
	   }
	 
	 
	 
	 
	 public void setLogOutRightCol() 
	   {
		
		 LogOutRightCol.click();
	   }
	 
	 public void setMyAccountDrop()
	   {
		
		 MyAccountDrop.click();
	   }
	 
	
	 public void setLogForgotPasswordContinue()
	   {
		
		 ForgotPasswordContinue.click();
	   }
	 
	 public String setForgotPasswordEmailPLH()
	   {
		
		return ForgotPasswordEmailPLH.getText();
	   }
	 
	 
	 
	 public void setForgotPasswordEmail(String Emailaddr)
	   {
		
		 
		ForgotPasswordEmail.sendKeys(Emailaddr);
	   }
	
	 
	 
	 public void setSearchBox(String SearchBoxx)
	   {
		 SearchBox.sendKeys(SearchBoxx);
	   }
	 
	 
	 
	 final Actions actionSearch = new Actions(driver);
	  public void setSearchBtn()
	   {
		  actionSearch.moveToElement(SearchBtn).click().build().perform(); 
		 // SearchBtn.click();
	   }
	
	/*1. Click on 'My Account' Dropmenu
	2. Click on 'Login' option (Validate ER-1)
	3. Enter valid email address into the 'E-Mail Address' field - <Refer Test Data>
	4. Enter valid password into the 'Password' field - <Refer Test Data>
	5. Click on 'Login' button (Validate ER-2)
*/
	
	
	
	
	
	
	

}
