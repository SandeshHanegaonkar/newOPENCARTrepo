    package com.opencart.PageObjects;
import com.opencart.TestCases.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

         public class RegistrationPage extends BaseClass
          {

	  
	    //  private static final String placeHolderName = null;
		public RegistrationPage(WebDriver rdriver)  //constructor
	     {

	      driver=rdriver;
	      PageFactory.initElements(rdriver,this);

	     }
//                          /html/body/nav/div/div[2]/ul/li[2]/a/span[2]
		//id attribute is not available for this element
	   @FindBy(css="#top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > i.fa-solid.fa-caret-down")  //  //*[@id="top"]/div/div[2]/ul/li[2]/div/a/i[2]    @id=\"top\"]/div/div[2]/ul/li[2]/div/a/i[2]
	   WebElement regmyAccount;
//#top > div > div.nav.float-end > ul > li:nth-child(2) > div > a > i.fa-solid.fa-caret-down
	   @FindBy(css="body > nav:nth-child(2) > div:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(2) > div:nth-child(1) > ul:nth-child(2) > li:nth-child(1) > a:nth-child(1)")
	   WebElement regiopt;

	   @FindBy(id="input-firstname")  //input-firstname
	   WebElement regtxtfirstname;

	   @FindBy(name="lastname")
	   WebElement regtxtLastname;

	   @FindBy(name="email")
	   WebElement   regtxtemail;

	   @FindBy(name="telephone")
	   WebElement   regtxttelephone;
	   
	   
	   @FindBy(id="input-password")//input-password
	   WebElement regtxtpassword;
	   
	   
	   @FindBy(id="input-confirm")
	   WebElement regtxtConfpassword;
//#content > form > fieldset:nth-child(3) > div > div > label:nth-child(1) > input[type=radio]
	   @FindBy(xpath="//input[@name='newsletter' and @value='1']")
	   WebElement regbtnnewsletter1;

	   
	   @FindBy(xpath="//input[@id='input-newsletter' and @value='0']")
			   WebElement regbtnnewsletter0;

	   @FindBy(xpath="//input[@name='agree']")
	   WebElement   regbtnagree;
   
	   @FindBy(xpath="/html/body/div[2]/div/div/form/div/div/input[2]")  ////*[@id="content"]/div/a
	   WebElement regbtnsubmit;

	/*   WebDriverWait wait = new WebDriverWait(webDriver, timeoutInSeconds);
	   wait.until(ExpectedConditions.visibilityOfElementLocated(By.id<locator>));
	*/
	 
	   @FindBy(css="#content > div > div > a")                 //html/body/main/div[2]/div/div/div/a
	
	   WebElement regbtnsubmit2; 

	
	  

	   @FindBy(id="error-firstname")
	   WebElement regerrfirstname;

	   @FindBy(id="error-lastname")
	   WebElement regerrLastname;

	   @FindBy(id="error-email")
	   WebElement   regerremail;

	   @FindBy(id="error-password")
	   WebElement regerrpassword;                 //regerrConfpassword
	  
	   @FindBy(xpath="/html/body/div[2]/div/div/form/fieldset[2]/div[2]/div/div")
	   WebElement regerrConfpassword;
	   
	   @FindBy(xpath="/html/body/div[2]/div/div/form/fieldset[1]/div[5]/div/div")
	   WebElement regerrTelephone;
	   // /html/body/div[2]/div/div/form/fieldset[1]/div[5]/div/div
	  // @FindBy(xpath("//a[Text()='Subscribe / unsubscribe to newsletter']"));  //#content > ul:nth-child(8) > li > a     Subscribe / unsubscribe to newsletter
	  // @FindBy(xpath=" //button[@type='submit'] ")
	   @FindBy(linkText="Subscribe / unsubscribe to newsletter")
	 //  driver.findElement(By.linkText("click here")).click();	
	   WebElement sub_unsub; 
	   
	    //#content > ul:nth-child(8) > li > a         //a[contains(.,'Add New Button')]
	   
	   
	   
	   
	   
	   
	   
	   final Actions actionmy = new Actions(driver);
	   public void setMyAccount()
	   {
		  // final Actions actionmy = new Actions(driver);
		      actionmy.moveToElement(regmyAccount).click().build().perform();   
		  // regmyAccount.click();
	   }

          

	public void setRegiopt()
	   {
		   regiopt.click();
	   }


	   public void setRegfirstname(String fname)
	   {
		   regtxtfirstname.sendKeys(fname);
	   }



	   public void setReglastname(String lname)
	   {
		   regtxtLastname.sendKeys(lname);
	   }


	   public void setRegemail(String remail)
	   {
		   regtxtemail.sendKeys(remail);
	   }

	   
	   public void setRegTelephone(String rTelephone)
	   {
		   regtxttelephone.sendKeys(rTelephone);
	   }

	   public void setRegpassword(String rpassword)
	   {
		   regtxtpassword.sendKeys(rpassword);
	   }

	   
	   public void setRegConfpassword(String rpassword)
	   {
		   regtxtConfpassword.sendKeys(rpassword);
	   }
	   
	   
	   
	   final Actions action1 = new Actions(driver);
	   
	   public void setbtnNewsletter()
	   {
		      action1.moveToElement( regbtnnewsletter1).click().build().perform(); 
		  // regbtnnewsletter.click();
	   }

	   final Actions action2 = new Actions(driver);
	   public void setRegagree()

	   {
		      action1.moveToElement(regbtnagree).click().build().perform(); 
		//   regbtnagree.click();
	   }
	   final Actions action3 = new Actions(driver);
	   public void setRegsubmit()

	   {
		    action1.moveToElement(regbtnsubmit).click().build().perform(); 
		  // regbtnsubmit.click();
	   }
	         public void setRegsubmit2() throws InterruptedException
	   {
	        	 Thread.sleep(3000);
		    action1.moveToElement(regbtnsubmit2).click().build().perform(); 
		   //  regbtnsubmit2.click();
	
	   
	   }	   
	   	          public String seterrfirstname()
			   {
				 return regerrfirstname.getText();
			   }


			   public String seterrlastname()
			   {
				   return regerrLastname.getText();
				
				
			   }


		    	public  String seterremail()
			   {
				 return regerremail.getText();
			   }


			   public String seterrpassword()
			   {
				   return regerrpassword.getText();
			   }
			   
			   public String seterrConfpassword()
			   {
				   return regerrConfpassword.getText();
			   }
			   
			   
			   
			   
			   
			   public String seterrTelephone()
			   {
				   return regerrTelephone.getText();
			   }
	   
			   
			   final Actions action4 = new Actions(driver);
			   public void subunsub() throws InterruptedException
			   {
				   Thread.sleep(3000);
				   Thread.sleep(3000);
				   action4.moveToElement(sub_unsub).doubleClick().build().perform(); 
				  // sub_unsub.click();
			   }	
			   @FindBy(id="input-firstname")
			   WebElement regplhfirstname;

			   @FindBy(name="lastname")
			   WebElement regplhLastname;

			   @FindBy(name="email")
			   WebElement   regplhemail;

			   @FindBy(id="input-password")
			   WebElement regplhpassword;
			   
			   

         public String RegPLHfirstname()
         { 

      String plh1 = regplhfirstname.getAttribute("placeholder");
       	  logger.info("This is PLACEHOLDER for firstname             "+plh1);
       	return plh1;
       	           
         }
	    	       
	      public String RegPLHlastname()
	      {

	    	  String plh2 = regplhLastname.getAttribute("placeholder");
	    	  logger.warn("This is PLACEHOLDER for lastname   "+plh2);
	    	  return plh2;
	    	   
	            }
		   
		  public String RegPLHemail()
		  {  
			  //    WebElement searchBox = driver.findElement(By.id("edit-keys"));

			    //    String placeText =regplhemail.getAttribute("placeholder");

			  String plh3 =regplhemail.getAttribute("placeholder");
			  logger.info("This is my Email_ID                 "+plh3);	              
		                return plh3;
				
		        }
		
			
		  public String RegPLHpassword()
		  {  
			  //    WebElement searchBox = driver.findElement(By.id("edit-keys"));

			    //    String placeText = regplhpassword.getAttribute("placeholder");

			  String plh4= regplhpassword.getAttribute("placeholder");
			  logger.info("This is PLACEHOLDER for password    "+plh4);
			  return plh4;
		  }
		  
       




          public void setNewsLetterNO() {
               WebElement NewsLetterNO=driver.findElement(By.cssSelector("input[value='0']"));
               NewsLetterNO.click();	
           
          }




           public void setNewsLetterYES() {
                WebElement NewsLetterYES=driver.findElement(By.cssSelector("input[value='1']"));
               NewsLetterYES.click();	

           }




		  public void NavigateToNext() throws InterruptedException {
		  WebElement continueButtonnavTo=driver.findElement(By.cssSelector("a[class='btn btn-primary']"));
		  Thread.sleep(3000);
		continueButtonnavTo.click();}
}