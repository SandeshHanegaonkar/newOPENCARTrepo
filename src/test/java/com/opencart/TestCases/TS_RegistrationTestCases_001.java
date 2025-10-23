package com.opencart.TestCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
 
import org.testng.annotations.Test;

import com.opencart.PageObjects.RegistrationPage;


  
public class TS_RegistrationTestCases_001 extends BaseClass {
	//RegistrationPage RP=new RegistrationPage(driver);
@Test
public  void RegistrationTest1() throws IOException, InterruptedException
{	  

          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	   //   logger.warn("This is my firstname");	       
	      RP.setReglastname("hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("saande4444444443333333!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		//  RP.setRegTelephone("9221289953");
		  RP.setRegpassword("sandeerr");
	      //logger.warn("My password is entered!");
		  RP.setRegConfpassword("sandeerr");
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	  RP.setRegagree();
		  String Heading= driver.getTitle();
		  logger.info("Page Title Before submitting!!!!11");
		  Thread.sleep(3000);		
		  logger.info(Heading);
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
          Heading= driver.getTitle();
        
          Thread.sleep(3000);
          logger.info(Heading);
          if(driver.getTitle().equals("Your Account Has Been Created!"))
          {
        	  //Your Account Has Been Created!         
          logger.info("You have created +Heading+ successfully!");  //"You have created new account successfully!" 	               
 	      RP.setRegsubmit2();
 	      String Heading2= driver.getTitle(); 
 	      logger.info(Heading2);
 	      if(driver.getTitle().equals("My Account"))//Your Account Has Been Created!
 	      {  
  	      logger.info("We have been taken to My Account page successfully!");
 	      logger.info("Test-Case 001 is PASSED!");
 	     
          }
 	      Assert.assertTrue(true);
 	      }
        
          else
            {      logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                  logger.info("Test-Case 001 is FAILED!");
                  //  CaptureScreen(driver,"RegistrationTest1");
                  Assert.assertTrue(false);
                  logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                logger.info("Test-Case 001 is FAILED!");    
        }
}


@Test
public  void RegistrationTest2() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.warn("This is my firstname");	       
	      RP.setReglastname("hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("saande4444444443333333!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		  RP.setRegTelephone("9221289953");
		  RP.setRegpassword("sandeerr");
	      //logger.warn("My password is entered!");
		  RP.setRegConfpassword("sandeerr");
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	  RP.setRegagree();
		  String Heading= driver.getTitle();
		  logger.info("Page Title Before submitting!!!!11");
		  Thread.sleep(3000);		
		  logger.info(Heading);
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
          Heading= driver.getTitle();
        
          Thread.sleep(3000);
          logger.info(Heading);
          if(driver.getTitle().equals("Your Account Has Been Created!"))
          {
        	  //Your Account Has Been Created!         
          logger.info("You have created +Heading+ successfully!");  //"You have created new account successfully!" 	               
 	      RP.setRegsubmit2();
 	      String Heading2= driver.getTitle(); 
 	      logger.info(Heading2);
 	      if(driver.getTitle().equals("My Account"))//Your Account Has Been Created!
 	      {  
  	      logger.error("We have been taken to My Account page successfully!");
 	      logger.fatal("Test-Case 001 is PASSED!");
 	     
          }
 	      Assert.assertTrue(true);
 	      }
        
          else
            {      logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                  logger.info("Test-Case 001 is FAILED!");
                  //  CaptureScreen(driver,"RegistrationTest1");
                  Assert.assertTrue(false);
                  logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                logger.info("Test-Case 001 is FAILED!");    }
        }
     
    	   

  
  
       @Test
public  void RegistrationTest3() throws IOException, InterruptedException{
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
         RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	    
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
          
           String b1=RP.seterrfirstname();
	     if(b1.equals("First Name must be between 1 and 32 characters!"))
	     {
	    	 logger.fatal("TestCase is being tested!");
	    	 logger.fatal("Text must be between 1 and 32 characters!");
	    	// Assert.assertTrue(true);
	    	 logger.error("TestCase is being tested!");
	    	 String b2=RP.seterrlastname();
	     if(b2.equals("Last Name must be between 1 and 32 characters!"))
	     {
	    	// Assert.assertTrue(true);
	    	 logger.info("TestCase is being tested!");
	    	 String b3=RP.seterremail();
        	 
         if(b3.equals("E-Mail Address does not appear to be valid!"))
         {
        	// Assert.assertTrue(true);
        	 logger.info("TestCase is being tested!");
        	 String b4=RP.seterrpassword();
         if(b4.equals("Password must be between 4 and 20 characters!")) { 
        	 Assert.assertTrue(true);
        	 logger.info("TestCase is=========== Passed!");
         }
	     }}
	     else
	    	 Assert.assertTrue(false);
	     logger.info("TestCase is============= Failed!");
	    	 }
  } 
  
  
   
  
  
  
  
    
   
  
  @Test
public  void RegistrationTest4() throws IOException, InterruptedException{
	//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	     // RP.setRegfirstname("");
	      logger.warn("firstname not enterd");
	       
	     // RP.setReglastname("");
		  logger.warn("lastname not enterd");
		   
		 // RP.setRegemail("");
		  logger.warn(" Email_ID not enterd");
			
		//  RP.setRegpassword("");
		  logger.warn("password not enterd");
			
		//  RP.setbtnNewsletter();
		 
		 // RP.setRegagree();
		 // logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	     
	     String b1=RP.seterrfirstname();
	     if(b1.equals("First Name must be between 1 and 32 characters!"))
	     {
	    	 logger.fatal("TestCase is being tested!");
	    	 logger.fatal("Text must be between 1 and 32 characters!");
	    	// Assert.assertTrue(true);
	    	 logger.error("TestCase is being tested!");
	    	 String b2=RP.seterrlastname();
	     if(b2.equals("Last Name must be between 1 and 32 characters!"))
	     {
	    	// Assert.assertTrue(true);
	    	 logger.info("TestCase is being tested!");
	    	 String b3=RP.seterremail();
        	 
         if(b3.equals("E-Mail Address does not appear to be valid!"))
         {
        	// Assert.assertTrue(true);
        	 logger.info("TestCase is being tested!");
        	 String b4=RP.seterrpassword();
         if(b4.equals("Password must be between 4 and 20 characters!")) { 
        	 Assert.assertTrue(true);
        	 logger.info("TestCase is=========== Passed!");
         }
	     }}
	     else
	    	 Assert.assertTrue(false);
	     logger.info("TestCase is============= Failed!");
	    	 }
  } 
  
 
   @Test
public  void RegistrationTest5() throws IOException, InterruptedException{
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.warn("firstname");
	       
	      RP.setReglastname("hanerrttnegkaar");
		  logger.warn("lastname");
		   
		  RP.setRegemail("sandesh33rr311111111111111111141uu11234@gmail.com");
		  logger.warn(" Email_ID");
			
		  RP.setRegpassword("sandeerrsshh18731u2374");
		  logger.warn("password is entered!");
			
		  RP.setbtnNewsletter();
		  logger.warn("This is an info message");			
    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
  
  
          RP.setRegsubmit2();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
  
	      Thread.sleep(3000);
          RP.subunsub();
          Thread.sleep(3000);
        WebElement Headnewslett=driver.findElement(By.id("input-newsletter")) ;
         boolean SubStatus=Headnewslett.isSelected();
       
         if(SubStatus=true) 
        	 { 
        	 Assert.assertTrue(true);
        	 logger.info("Yes' option is displayed as SELECTED by default in the Newsletter page");
        	 logger.info("Test-Case is PASSED");
        	 }     	  
         else
         {
        	 Assert.assertTrue(false);
        	 logger.info("Yes' option is NOT displayed as SELECTED by default in the Newsletter page");
        	 logger.info("Test-Case is FAILED");
        	
      }            
     
    }
  
  
	
	@Test
public  void RegistrationTest6() throws IOException, InterruptedException{
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.warn("This is my firstname");
	       
	      RP.setReglastname("hanerrttnegkaar");
		  logger.warn("This is my lastname");
		   
		  RP.setRegemail("sandesh33rr311141uu211111111111111234@gmail.com");
		  logger.warn("This is my Email_ID");
			
		  RP.setRegpassword("sandeerrsshh18731u2374");
		  logger.warn("My password is entered!");
			

    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
	      
	      RP.setRegsubmit2();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
  
	      Thread.sleep(3000);
          RP.subunsub();
          Thread.sleep(3000);
          Thread.sleep(3000);
          WebElement Headnewslett=driver.findElement(By.id("input-newsletter")) ;
          boolean SubStatus=Headnewslett.isSelected();
          logger.info("the value="+SubStatus);
          logger.info("the value="+SubStatus);
          logger.info("the value="+SubStatus);
          logger.info("the value="+SubStatus);
          boolean chkstatus=false;
          if(SubStatus!=true) 
        	 { 

         	 Assert.assertTrue(true);
         	 logger.info("NO option is displayed as SELECTED by default in the Newsletter page");
          	 logger.info("Test-Case is PASSED");	
         	
             }     	  
         
          else
        
          {
        	  Assert.assertTrue(false);
        	  logger.info("Yes' option is displayed as SELECTED by default in the Newsletter page");
          	 logger.info("Test-Case is FAILED");
          	       	
         	
          }            
     
     }

  
	
          @Test
          public  void RegistrationTest73() throws InterruptedException {
	      String Heading1,Heading2,Heading3 = null;
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      logger.info("MYACOUNT");
	      Thread.sleep(3000);
	      RP.setRegiopt(); 
	      Heading1= driver.getTitle();
	      logger.info(" "+Heading1);
          RP.setMyAccount(); 
          logger.info("MYACCOUNT");  		
WebElement Loginn =driver.findElement(By.xpath("/html/body/nav/div/div[2]/ul/li[2]/div/ul/li[2]/a"));
Thread.sleep(2000);
Loginn.click(); 
logger.info("Loginn.click()");//Reg/html/body/main/div[2]/div/aside/div/a[2]
WebElement NewCousT=driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div/div[1]/div/div/a"));
WebElement ClkRegCol=driver.findElement(By.xpath("/html/body/main/div[2]/div/aside/div/a[2]"));
Thread.sleep(2000);
Thread.sleep(2000);
try{
	 NewCousT.click();
	 }
catch(StaleElementReferenceException e){
	 
	 NewCousT=driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div/div[1]/div/div/a"));
	 NewCousT.click();	
	 Thread.sleep(2000);
	 Thread.sleep(2000);
	 Heading2= driver.getTitle(); 
	 logger.info(""+Heading2);
    }
logger.info(" NewCousT.click()");

Thread.sleep(2000);
Thread.sleep(2000); 
 try{
	 ClkRegCol.click();
	 }
 catch(StaleElementReferenceException e){
	 
	 ClkRegCol=driver.findElement(By.xpath("/html/body/main/div[2]/div/aside/div/a[2]"));
	 ClkRegCol.click();	
	 Thread.sleep(2000);
	 Thread.sleep(2000); 
	  Heading3= driver.getTitle();	
	  logger.info(""+Heading3);
	 
     }
 
 
if(Heading1.equals("Register Account"))
  { 
	logger.info("WE ENTERED INTO IF CONDITION STATEMENTS");
   {
  Thread.sleep(2000);
 // RP.setMyAccount(); 

  Thread.sleep(2000);
  if(Heading3.equals("Register Account"))
  {
	  Assert.assertTrue(true);
	  logger.warn("TestCase is Passed");
  }
  
   }}
   
 else 
 
 {
	 Assert.assertTrue(false);
 
	 logger.warn("TestCase is Passed");
	 
   }}
   



 
  
   
  
   @Test
public  void RegistrationTest7() throws IOException, InterruptedException{
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.warn("This is my firstname");
	       
	      RP.setReglastname("hanerrttnegkaar");
		  logger.warn("This is my lastname");
		   
		  RP.setRegemail("sandesh33rr311141uu234@gmail.com");
		  logger.warn("This is my Email_ID");
			
		  RP.setRegpassword("sandeerrsshh18731u2374");
		  logger.warn("My password is entered!");
			
			 RP.setRegConfpassword("18731u2374sandeerrsshh");  //differnt passwrd
		  logger.warn("My password is entered!");
			
			
			
		  RP.setbtnNewsletter();
		  logger.warn("This is an info message");			
    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
  
  ///'Password confirmation does not match password!///////
  
  
  }	
  
  
  
  
  
          @Test
          public  void RegistrationTest8() throws IOException, InterruptedException{
          //C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
        	String Wmessage;
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.warn("This is my firstname");
	       
	      RP.setReglastname("hanerrttnegkaar");
		  logger.warn("This is my lastname");
		   
		  RP.setRegemail("sandesh33rr311141uu234@gmail.com");
		  logger.warn("This is my Email_ID");
			
		  RP.setRegpassword("sandeerrsshh18731u2374");
		  logger.warn("My password is entered!");
		  
		  RP.setRegConfpassword("sandeerrsshh18731u2374");
		  logger.warn("Confirmed password is entered!");
			
		  RP.setbtnNewsletter();
		  logger.warn("This is an info message");			
    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
	     
	      Thread.sleep(3000);
	      WebElement WarningMassege=driver.findElement(By.tagName("dirv"));
	    	
	    //  String Wmessage;
	    		WarningMassege=driver.findElement(By.tagName("dirv"));
	    	    Wmessage=WarningMassege.getText();
	    		logger.info("WARNINGMASSEGE"+Wmessage);
	    			//}
	    		logger.info(Wmessage);
	    		
	      //[class='alert alert-danger alert-dismissible']));
	     
		if( Wmessage!="'Warning: E-Mail Address is already registered!' should be displayed" ) 
	    
	      { 
	    	Assert.assertTrue(true);
	    	logger.info("Warning:'E-Mail Address is already registered!' is displayed");
	    	logger.info("TestCase is PASSED!");
	    } 
   
	    else 
	    {Assert.assertTrue(false);
	    logger.info("Warning: E-Mail Address is already registered!' is NOT displayed");
	    	logger.info("TestCase is FAILED!");}
	    	
   }

   
   
          @Test
          public  void RegistrationTestt9() throws IOException, InterruptedException{
          //C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
        RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.warn("This is my firstname");
	       
	      RP.setReglastname("hanerrttnegkaar");
		  logger.warn("This is my lastname");
		   
		  RP.setRegemail("sandesh33rr311141uu234@gmail.com");
		  logger.warn("This is my Email_ID");
			
		  RP.setRegpassword("sandeerrsshh18731u2374");
		  logger.warn("My password is entered!");
			
		  RP.setbtnNewsletter();
		  logger.warn("This is an info message");			
    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
  WebElement FildErrMsg=driver.findElement(By.id("error-email"));
 if(FildErrMsg.isSelected())
 {
  Assert.assertTrue(true);

 logger.info("FieldErr");
 
  }
 else
	 Assert.assertTrue(false);
	 
	 }
  

  
  
   @Test
public  void RegistrationTest10() throws IOException, InterruptedException{
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
         RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.info("This is my firstname");
	       
	      RP.setReglastname("hanerrttnegkaar");
		  logger.info("This is my lastname");
		   
		  RP.setRegemail("sandesh33rr311141uu234@gmail.com");
		  logger.info("This is my Email_ID");
			
		  RP.setRegTelephone("2123");
		  RP.setRegpassword("sandeerr");
	      //logger.warn("My password is entered!");
		 
		  RP.setRegConfpassword("sandeerr");
			
		  RP.setbtnNewsletter();
		  logger.info("This is an info message");			
    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
  
  	      logger.info("NEW Account data is submitted");
  WebElement FildErrMsg=driver.findElement(By.id("error-email"));
 if(FildErrMsg.isSelected())
 {
  Assert.assertTrue(true);

 logger.info("FieldErr");
 
  }
 else
 {
	 Assert.assertTrue(false);
 }
   }
	 
  

  
  
  
  
  
  
  

  
  
  
  
  
   @Test
public  void RegistrationTest11() throws IOException, InterruptedException{
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriidnddeep");
	      logger.warn("This is my firstname");
	       
	      RP.setReglastname("hanerrttnegkaar");
		  logger.warn("This is my lastname");
		   
		  RP.setRegemail("sandesh33rr311141uu234@gmail.com");
		  logger.warn("This is my Email_ID");
			
		  RP.setRegpassword("sandeerrsshh18731u2374");
		  logger.warn("My password is entered!");
			
		  RP.setbtnNewsletter();
		  logger.warn("This is an info message");			
    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
   
      }
  
  
  
 
  
          @Test
          public  void RegistrationTest13() throws IOException, InterruptedException{
        	  RegistrationPage RP=new RegistrationPage(driver);
    	      Thread.sleep(3000);
    	      RP.setMyAccount(); 
    	      Thread.sleep(3000);
    	      RP.setRegiopt();
    String PLH1=RP.RegPLHfirstname();
    	       
    String PLH2=RP.RegPLHlastname();
    		   
    String PLH3=RP.RegPLHemail();
    		  			
    String PLH4=RP.RegPLHpassword();
   
    if(PLH1.equals("First Name") & PLH2.equals("Last Name") & PLH3.equals("E-Mail") & PLH4.equals("Password")) {
        	 Assert.assertTrue(true);
        	 logger.info("Proper Placeholder texts is displayed in these fields");		
        	 logger.info("Test-Case is PASSED");		
     	    
         }
         else 
         { 
        	 Assert.assertTrue(false);
    	 logger.info("Proper Placeholder texts is Not displayed in these fields");		
    	 logger.info("Test-Case is FAILED");
    	 }
	  		
    }
 
            //#F00        ///////    content "* "  bold  #ff000d         ///////////
            @Test
            public  void RegistrationTest14() throws IOException, InterruptedException{
            //C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
	        // String innerHTMLText;
            RegistrationPage RP=new RegistrationPage(driver);
	        Thread.sleep(3000);
	        RP.setMyAccount(); 
	        Thread.sleep(3000);
	        RP.setRegiopt();	  
	      
	        WebElement pseudoEle1=driver.findElement(By.xpath("/html/body/main/div[2]/div/div/form/fieldset[1]/div[1]/label"));
	        String parentcolor1=pseudoEle1.getCssValue("color");
	     //   logger.info("parentcolor1==> "+parentcolor1);      
	        String parentcontent1=pseudoEle1.getCssValue("content");
	      //  logger.info("parentcontent1==> "+parentcontent1);	       
	        String PseudoColor1;	          	        	        	        
	        PseudoColor1 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('color');",pseudoEle1).toString();
	      //  logger.info("PseudoColor1==> "+PseudoColor1);	       	      	      
	        String PseudoContent1;
	        PseudoContent1 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('content');",pseudoEle1).toString();
		  //  logger.info("PseudoContent1==> "+PseudoContent1);
          
		    
		    WebElement pseudoEle2=driver.findElement(By.xpath("/html[1]/body[1]/main[1]/div[2]/div[1]/div[1]/form[1]/fieldset[1]/div[2]/label[1]"));
	        String parentcolor2=pseudoEle2.getCssValue("color");
	     //   logger.info("parentcolor2==> "+parentcolor2);      
	        String parentcontent2=pseudoEle2.getCssValue("content");
	     //   logger.info("parentcontent2==> "+parentcontent2);	       
	        String PseudoColor2;	          	        	        	        
	        PseudoColor2 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('color');",pseudoEle2).toString();
	      //  logger.info("PseudoColor2==> "+PseudoColor2);         	      
	        String PseudoContent2;
	        PseudoContent2 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('content');",pseudoEle2).toString();
		   // logger.info("PseudoContent2==> "+PseudoContent2);
          
		    
		    
		    WebElement pseudoEle3=driver.findElement(By.xpath("/html[1]/body[1]/main[1]/div[2]/div[1]/div[1]/form[1]/fieldset[1]/div[3]/label[1]"));
	        String parentcolor3=pseudoEle3.getCssValue("color");
	      //  logger.info("parentcolor3==> "+parentcolor3);      
	        String parentcontent3 = pseudoEle3.getCssValue("content");
	       // logger.info("parentcontent3==> "+parentcontent3);	       
	        String PseudoColor3;	          	        	        	       
	        PseudoColor3 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('color');",pseudoEle3).toString();
	      //  logger.info("PseudoColor3==> "+PseudoColor3);
	        String PseudoContent3;
	        PseudoContent3 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('content');",pseudoEle3).toString();
		  //  logger.info("PseudoContent3==> "+PseudoContent3);
          
	      	      
	        
	        
		    WebElement pseudoEle4=driver.findElement(By.xpath("/html[1]/body[1]/main[1]/div[2]/div[1]/div[1]/form[1]/fieldset[2]/div[1]/label[1]"));
	        String parentcolor4=pseudoEle4.getCssValue("color");
	     //   logger.info("parentcolor4==> "+parentcolor4);  
	        String parentcontent4=pseudoEle4.getCssValue("content");
	    //    logger.info("parentcontent4==> "+parentcontent4);	       
	        String PseudoColor4;	          	        	        	       
	        PseudoColor4 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('color');",pseudoEle4).toString();
	    //    logger.info("PseudoColor4==> "+PseudoColor4);
	        String PseudoContent4;
	        PseudoContent4 = ((JavascriptExecutor)driver).executeScript("return window.getComputedStyle(arguments[0] , ':before').getPropertyValue('content');",pseudoEle4).toString();
		//    logger.info("PseudoContent4==> "+PseudoContent4);
          
		    if(PseudoColor1.equals("rgb(255, 0, 0)") & PseudoContent1.equals("\"* \"")) {
		    
		    logger.info("First Name Field in the Test Steps is marked with red color * symbol");
		    if(PseudoColor2.equals("rgb(255, 0, 0)") & PseudoContent2.equals("\"* \"")) {
		    	 logger.info("Last Name Field in the Test Steps is marked with red color * symbol");
		    	 if(PseudoColor3.equals("rgb(255, 0, 0)") & PseudoContent3.equals("\"* \"")) {
		    		 logger.info("E-Mail Field in the Test Steps is marked with red color * symbol");
		    		 if(PseudoColor4.equals("rgb(255, 0, 0)") & PseudoContent4.equals("\"* \"")) {
		    			 logger.info("Password Field in the Test Steps is marked with red color * symbol");
		    			Assert.assertTrue(true);
		    			 logger.info(" All the specified Fields in the Test Steps are marked with red color * symbol");
		    		 }}}}
		    		 else 
		    		 {
		    			 Assert.assertTrue(false);
		        		 logger.info(" All the specified Fields in the Test Steps are NOT marked with red color * symbol");
                      }}
		    	 
	
 		 


 		  
 		  
 		  
  
	
	
	
	
	
	
  
   
  
                  //  DATABASE---MATCH//
   @Test    // ============================//
public  void RegistrationTest15() throws IOException, InterruptedException{
   
	   {
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
      
          
         RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("sadiriiidnddeep");//
	      logger.warn("This is my firrstname");
	       
	      RP.setReglastname("hanerrttnnegkaar");
		  logger.warn("This is my lasttname");
		   
		  RP.setRegemail("sandesh33rr31114111uuu234@gmail.com");
		  logger.warn("This is my Email_ID");
			
		  RP.setRegpassword("sandeerrsshh187331u2374");
		  logger.warn("My password is entered!");
			
		  RP.setbtnNewsletter();
		  logger.warn("This is an info message");			
    	 
		  RP.setRegagree();
		  logger.info("I am agree ");
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted"); //
	      String message=driver.getTitle();
	      logger.info(message);
	      if(message.equals("Register Account"))  
	      {
	    	  Assert.assertTrue(true);
	    	  logger.info(message+"is succssessfully created");
	    	  }
	      else 
	    	  //{
	    	  Assert.assertTrue(false);
	    	 // logger.info(message+"is NOT succssessfully created");
	    		  
	    	    }  	
     		  
	   }                  
	  
/*
@Test
public  void RegistrationTest16() throws IOException, InterruptedException{

          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);
	      RP.setRegiopt();
	      RP.setRegfirstname("   ");
	      logger.warn("In firstname field only spaces are entered");
	       
	      RP.setReglastname("   ");
		  logger.warn("In lastname field only spaces are entered");
		   
		  RP.setRegemail("   ");
		  logger.warn("In Email_ID field only spaces are entered");
		  RP.setRegTelephone("   ");
		  RP.setRegpassword("    ");
	      logger.warn("My password is entered!");
		  RP.setRegConfpassword("   ");	
		  
		  logger.warn("In Confirm-password field only spaces are entered");
		  
		  RP.setRegConfpassword("   ");
		  logger.warn("In Confirm-password field only spaces are entered");
			
		  RP.setbtnNewsletter();
		 
		  RP.setRegagree();
		  logger.info("I am agree ");
		
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	     
	     String b1=RP.seterrfirstname();
	     if(b1.contentEquals("First Name must be between 1 and 32 characterssssssssssss!"))
	     {
	    	// Assert.assertTrue(true);
	    	 logger.info("TestCase is being tested!");
	    	 String b2=RP.seterrlastname();
	    	 logger.info("TestCase is being tested!"+b2);
	     if(b2.contentEquals("First Name must be between 1 and 32 characterssssssssssss!"))
	     {
	    	// Assert.assertTrue(true);
	    	 logger.info("TestCase is being tested!");
	    	 String b3=RP.seterremail();
        	 
         if(b3.contentEquals("E-Mail Address does not appear to be valid!"))
         {
        	// Assert.assertTrue(true);
        	 logger.info("TestCase is being tested!");
        	 String b4=RP.seterrTelephone();
         if(b4.contentEquals("Telephone must be between 4 and 20 characters!")) { 
        	// Assert.assertTrue(true);
        	 logger.info("TestCase is being tested!");
        	 String b5=RP.seterrpassword();
        	  if(b5.contentEquals("                         "))
         {
        	// Assert.assertTrue(true);
        	 logger.info("TestCase is being tested!");
        	 String b6=RP.seterrConfpassword();
         if(b6.contentEquals("Confirm Password must be between 4 and 20 characters!")) { 
        	 Assert.assertTrue(true);
        	 logger.info("TestCase is Passed!");
        	  String b6=RP.seterrConfpassword();
         if(b6.contentEquals("Confirmed Password must be between 4 and 20 characters!")) { 
        	 Assert.assertTrue(true);
         }}
	     
	     else//{
	    	 Assert.assertTrue(false);
	    // logger.info("TestCase is Failed!");
	    	 }
	     
         }

*/


@Test
public  void RegistrationTest17() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	      RP.setRegfirstname("     sadiriidnddeep");
	      logger.warn("        This is my firstname");	       
	      RP.setReglastname("       hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("          saande4444444443333333!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		  RP.setRegTelephone("      9221289953");
		  RP.setRegpassword("        sandeerr");
	      //logger.warn("My password is entered!");
		  RP.setRegConfpassword("    sandeerr");
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	  RP.setRegagree();
		  String Heading= driver.getTitle();
		  logger.info("Page Title Before submitting!!!!11");
		  Thread.sleep(3000);		
		  logger.info(Heading);
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
          Heading= driver.getTitle();
        
          Thread.sleep(3000);
          logger.info(Heading);
          if(driver.getTitle().equals("Your Account Has Been Created!"))
          {
        	  //Your Account Has Been Created!         
          logger.info("You have created +Heading+ successfully!");  //"You have created new account successfully!" 	               
 	      RP.setRegsubmit2();
 	      String Heading2= driver.getTitle(); 
 	      logger.info(Heading2);
 	      if(driver.getTitle().equals("My Account"))//Your Account Has Been Created!
 	      {  
  	      logger.error("We have been taken to My Account page successfully!");
 	      logger.fatal("Test-Case 001 is PASSED!");
 	     
          }
 	      Assert.assertTrue(true);
 	      }
        
          else
            {      logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                  logger.info("Test-Case 001 is FAILED!");
                  //  CaptureScreen(driver,"RegistrationTest1");
                  Assert.assertTrue(false);
                  logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                logger.info("Test-Case 001 is FAILED!");    }
        }
    
    	






@Test
public  void RegistrationTest18() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	        Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	      RP.setRegfirstname("     sadiriidnddeep");
	      logger.warn("        This is my firstname");	       
	      RP.setReglastname("       hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("          saande4444444443333333!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		  RP.setRegTelephone("      9221289953");
		  RP.setRegpassword("        sandeerr");
	      //logger.warn("My password is entered!");
		  RP.setRegConfpassword("    sandeerr");
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	  RP.setRegagree();
		  String Heading= driver.getTitle();
		  logger.info("Page Title Before submitting!!!!11");
		  Thread.sleep(3000);		
		  logger.info(Heading);
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
          Heading= driver.getTitle();
        
          Thread.sleep(3000);
          logger.info(Heading);
          if(driver.getTitle().equals("Your Account Has Been Created!"))
          {
        	  //Your Account Has Been Created!         
          logger.info("You have created +Heading+ successfully!");  //"You have created new account successfully!" 	               
 	      RP.setRegsubmit2();
 	      String Heading2= driver.getTitle(); 
 	      logger.info(Heading2);
 	      if(driver.getTitle().equals("My Account"))//Your Account Has Been Created!
 	      {  
  	      logger.error("We have been taken to My Account page successfully!");
 	      logger.fatal("Test-Case 001 is PASSED!");
 	     
          }
 	      Assert.assertTrue(true);
 	      }
        
          else
            {      logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                  logger.info("Test-Case 001 is FAILED!");
                  //  CaptureScreen(driver,"RegistrationTest1");
                  Assert.assertTrue(false);
                  logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                logger.info("Test-Case 001 is FAILED!");    }
}
    
    	   








@Test
public  void RegistrationTest19() throws IOException, InterruptedException{  

         RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	      RP.setRegfirstname("     sadiriidnddeep");
	      logger.warn("        This is my firstname");	       
	      RP.setReglastname("       hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("          saande4444444443333333!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		  RP.setRegTelephone("      9221289953");
		  RP.setRegpassword("        sandeerr");
	      //logger.warn("My password is entered!");
		  RP.setRegConfpassword("    sandeerr");
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	  RP.setRegagree();
		  String Heading= driver.getTitle();
		  logger.info("Page Title Before submitting!!!!11");
		  Thread.sleep(3000);		
		  logger.info(Heading);
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
          Heading= driver.getTitle();
        
          Thread.sleep(3000);
          logger.info(Heading);
          if(driver.getTitle().equals("Your Account Has Been Created!"))
          {
        	  //Your Account Has Been Created!         
          logger.info("You have created +Heading+ successfully!");  //"You have created new account successfully!" 	               
 	      RP.setRegsubmit2();
 	      String Heading2= driver.getTitle(); 
 	      logger.info(Heading2);
 	      if(driver.getTitle().equals("My Account"))//Your Account Has Been Created!
 	      {  
  	      logger.error("We have been taken to My Account page successfully!");
 	      logger.fatal("Test-Case 001 is PASSED!");
 	     
          }
 	      Assert.assertTrue(true);
 	      }
        
          else
            {      logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                  logger.info("Test-Case 001 is FAILED!");
                  //  CaptureScreen(driver,"RegistrationTest1");
                  Assert.assertTrue(false);
                  logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                logger.info("Test-Case 001 is FAILED!");    }
        }
     
    	   
@Test
public  void RegistrationTest20() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	     // RP.setRegagree();
	    	      
	      WebElement Agree=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/form[1]/div[1]/div[1]/input[1]"));
	    
         if(Agree.isSelected()) {
        	 Assert.assertTrue(false);
        	 logger.info("CheckBox is selected by Default");
        	 logger.info(" SO,Test-Case is FAILEED");
         }else {
        	 Assert.assertTrue(true);
        	 logger.info("CheckBox is not selected by Default");
        	 logger.info(" SO,Test-Case is PASSED");
         }}                     
 
    	 
@Test
public  void RegistrationTest21() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	      RP.setRegfirstname("     sadiriidnddeep");
	      logger.warn("        This is my firstname");	       
	      RP.setReglastname("       hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("          saande4444444443333333!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		  RP.setRegTelephone("      9221289953");
		  RP.setRegpassword("        sandeerr");
	      //logger.warn("My password is entered!");
		  RP.setRegConfpassword("    sandeerr");
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	 // RP.setRegagree();
    	 RP.setRegsubmit();
    	  String WarningMessage=driver.findElement(By.cssSelector(".alert.alert-danger.alert-dismissible")).getText();		
		  logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
        if(WarningMessage.equals("Warning: You must agree to the Privacy Policy!")){
        	Assert.assertTrue(true);
        	logger.info("Test-Case is PASSED");
        	}
        else{
        	Assert.assertTrue(false);
    	logger.info("Test-Case is FAILED");
        }
     
}



 




@Test
public  void RegistrationTest22() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	     // Thread.sleep(3000);              
	      RP.setRegiopt();

{WebElement loginnavTo=driver.findElement(By.cssSelector("aside[id='column-right'] a:nth-child(1)")); 
            loginnavTo.click();
            RP.setMyAccount(); 
   	     // Thread.sleep(3000);              
   	      RP.setRegiopt();}
            Thread.sleep(3000);
{WebElement RegisternavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(2)"));
           RegisternavTo.click();
           RP.setMyAccount(); 
  	     // Thread.sleep(3000);              
  	      RP.setRegiopt();
          // RP.NavigateToNext();
  	      }
           Thread.sleep(3000);
           {WebElement ForgottenPasswordnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(3)"));
Thread.sleep(3000); 
ForgottenPasswordnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();}
{WebElement MyAccountnavTo=driver.findElement(By.cssSelector("a:nth-child(4)"));
Thread.sleep(3000); 
MyAccountnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
Thread.sleep(3000);
{WebElement AddressBooknavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(5)"));
Thread.sleep(3000);
AddressBooknavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement WishListnavTo=driver.findElement(By.cssSelector("a:nth-child(6)"));
Thread.sleep(3000);
WishListnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement OrderListnavTo=driver.findElement(By.cssSelector("a:nth-child(7)"));
Thread.sleep(3000);
OrderListnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement DownloadsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(8)"));
Thread.sleep(3000);         
DownloadsnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement ReccuringPaymentsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(9)"));
Thread.sleep(3000);
ReccuringPaymentsnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement RewardPointsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(10)"));	      
Thread.sleep(3000);       
RewardPointsnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement ReturnsnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=account/return']"));
Thread.sleep(3000);
ReturnsnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement TransactionsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(12)"));      
Thread.sleep(3000);
TransactionsnavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 }
{WebElement NewsLetternavTo=driver.findElement(By.cssSelector("a:nth-child(13)"));
Thread.sleep(3000);
NewsLetternavTo.click();
RP.setMyAccount(); 
// Thread.sleep(3000);              
 RP.setRegiopt();
//RP.NavigateToNext();
 
 
  WebElement DextopnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=20']"));
  DextopnavTo.click();
  WebElement ShowAllDextopnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(1) > div:nth-child(2) > a:nth-child(2)"));
  ShowAllDextopnavTo.click();

  
  WebElement LaptopsNoteBooksnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=18']"));
  LaptopsNoteBooksnavTo.click();
  WebElement ShowAllLaptopsNoteBooksnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(2) > div:nth-child(2) > a:nth-child(2)"));
  ShowAllLaptopsNoteBooksnavTo.click();
 
  WebElement ComponentsnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=25']"));
  ComponentsnavTo.click();
  WebElement ShowAllComponentsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(3) > div:nth-child(2) > a:nth-child(2)"));
  ShowAllComponentsnavTo.click();
  
  RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
  
  
  
  WebElement TabletsnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=57']"));
  TabletsnavTo.click();
  RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
 
  WebElement SoftwarenavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=17']"));
  SoftwarenavTo.click();
  RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
 
  WebElement PhonesPDAsnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=24']"));
  PhonesPDAsnavTo.click();
  RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
  
  WebElement CamerasnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=33']"));
  CamerasnavTo.click();
  RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
  
  WebElement MP3playersnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=34']"));
 // WebElement ShowAllMP3playersnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(8) > div:nth-child(2) > a:nth-child(2)"));
//  ShowAllMP3playersnavTo.click();
 
 
 

 
 
 }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
}



	      
	      
	      
	      

@Test
public  void RegistrationTest23() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	     // Thread.sleep(3000);              
	      RP.setRegiopt();
	      RP.setRegfirstname("     sadiriidnddeep");
	      logger.warn("        This is my firstname");	       
	      RP.setReglastname("       hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("          saande4444444443333333!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		  RP.setRegTelephone("      9221289953");
		  RP.setRegpassword("        sandeerr");
	      //logger.warn("My password is entered!");
		  RP.setRegConfpassword("    sandeerr");
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	  RP.setRegagree();
		  String Heading= driver.getTitle();
		  logger.info("Page Title Before submitting!!!!11");
		  Thread.sleep(3000);		
		  logger.info(Heading);
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
          Heading= driver.getTitle();
        
          Thread.sleep(3000);
          logger.info(Heading);
          if(driver.getTitle().equals("Your Account Has Been Created!"))
          {
        	  //Your Account Has Been Created!         
          logger.info("You have created +Heading+ successfully!");  //"You have created new account successfully!" 	               
 	      RP.setRegsubmit2();
 	      String Heading2= driver.getTitle(); 
 	      logger.info(Heading2);
 	      if(driver.getTitle().equals("My Account"))//Your Account Has Been Created!
 	      {  
  	      logger.error("We have been taken to My Account page successfully!");
 	      logger.fatal("Test-Case 001 is PASSED!");
 	     
 	      }
 	      Assert.assertTrue(true);
 	      }
        
          else
            {      logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                  logger.info("Test-Case 001 is FAILED!");
                  //  CaptureScreen(driver,"RegistrationTest1");
                  Assert.assertTrue(false);
                  logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
                logger.info("Test-Case 001 is FAILED!");    }
        }
     
    	   





/*

@Test
public  void RegistrationTest24() throws IOException, InterruptedException{	  
    RegistrationPage RP=new RegistrationPage(driver);
    Thread.sleep(3000);
    RP.setMyAccount(); 
   // Thread.sleep(3000);              
    RP.setRegiopt();
{WebElement loginLinknavTo=driver.findElement(By.cssSelector("div[id='account-login'] li:nth-child(3) a:nth-child(1)"));
     loginLinknavTo.click();
     RP.setMyAccount(); 
     // Thread.sleep(3000);              
      RP.setRegiopt();}
     Thread.sleep(3000);
    // Thread.sleep(3000);
{WebElement loginnavTo=driver.findElement(By.cssSelector("aside[id='column-right'] a:nth-child(1)")); 
      loginnavTo.click();
      RP.setMyAccount(); 
	     // Thread.sleep(3000);              
	      RP.setRegiopt();}
      Thread.sleep(3000);
{WebElement RegisternavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(2)"));
     RegisternavTo.click();
     RP.setMyAccount(); 
     // Thread.sleep(3000);              
      RP.setRegiopt();
    // RP.NavigateToNext();
      }
     Thread.sleep(3000);
     {WebElement ForgottenPasswordnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(3)"));
Thread.sleep(3000); 
ForgottenPasswordnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();}
{WebElement MyAccountnavTo=driver.findElement(By.cssSelector("a:nth-child(4)"));
Thread.sleep(3000); 
MyAccountnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
Thread.sleep(3000);
{WebElement AddressBooknavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(5)"));
Thread.sleep(3000);
AddressBooknavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement WishListnavTo=driver.findElement(By.cssSelector("a:nth-child(6)"));
Thread.sleep(3000);
WishListnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement OrderListnavTo=driver.findElement(By.cssSelector("a:nth-child(7)"));
Thread.sleep(3000);
OrderListnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement DownloadsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(8)"));
Thread.sleep(3000);         
DownloadsnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement ReccuringPaymentsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(9)"));
Thread.sleep(3000);
ReccuringPaymentsnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement RewardPointsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(10)"));	      
Thread.sleep(3000);       
RewardPointsnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement ReturnsnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=account/return']"));
Thread.sleep(3000);
ReturnsnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement TransactionsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > aside:nth-child(2) > div:nth-child(1) > a:nth-child(12)"));      
Thread.sleep(3000);
TransactionsnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();
}
{WebElement NewsLetternavTo=driver.findElement(By.cssSelector("a:nth-child(13)"));
Thread.sleep(3000);
NewsLetternavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();
//RP.NavigateToNext();


WebElement DextopnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=20']"));
DextopnavTo.click();
WebElement ShowAllDextopnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(1) > div:nth-child(2) > a:nth-child(2)"));
ShowAllDextopnavTo.click();


WebElement LaptopsNoteBooksnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=18']"));
LaptopsNoteBooksnavTo.click();
WebElement ShowAllLaptopsNoteBooksnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(2) > div:nth-child(2) > a:nth-child(2)"));
ShowAllLaptopsNoteBooksnavTo.click();

WebElement ComponentsnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=25']"));
ComponentsnavTo.click();
WebElement ShowAllComponentsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(3) > div:nth-child(2) > a:nth-child(2)"));
ShowAllComponentsnavTo.click();

RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();



WebElement TabletsnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=57']"));
TabletsnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();

WebElement SoftwarenavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=17']"));
SoftwarenavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();

WebElement PhonesPDAsnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=24']"));
PhonesPDAsnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();

WebElement CamerasnavTo=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/category&path=33']"));
CamerasnavTo.click();
RP.setMyAccount(); 
//Thread.sleep(3000);              
RP.setRegiopt();

//WebElement MP3playersnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=34']"));
// WebElement ShowAllMP3playersnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(8) > div:nth-child(2) > a:nth-child(2)"));
//ShowAllMP3playersnavTo.click();
}}
               
  
*/






@Test
public  void RegistrationTest25() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               
	      RP.setRegiopt();
	      RP.setRegfirstname("     sadiriidnddeep");
	      logger.warn("        This is my firstname");	       
	      RP.setReglastname("       hanerrttnegkaar");
	      //logger.warn("This is my lastname");		   
		  RP.setRegemail("          saande4444444443333333!!!!!!!!!!!!!!4444444444@gmail.com");
  	      //logger.warn("This is my Email_ID");
		  RP.setRegTelephone("      9221289953");
		  RP.setRegpassword("        sandeerr");
	      //logger.warn("My password is entered!");
		
		  RP.setbtnNewsletter();
		  // logger.warn("This is an info message");			
    	  RP.setRegagree();
		  String Heading= driver.getTitle();
		  logger.info("Page Title Before submitting!!!!11");
		  Thread.sleep(3000);		
		  logger.info(Heading);
		  RP.setRegsubmit();
	      logger.info("I am submitting");
	      logger.info("NEW Account data is submitted");
         String WarningMessage=driver.findElement(By.cssSelector("#content > form > fieldset:nth-child(2) > div.form-group.required.has-error > div > div")).getText();
  
          Thread.sleep(3000);
          logger.info(Heading);
          if(WarningMessage.equals("Password confirmation does not match password!"))
          {
        	  logger.info(WarningMessage);
        	 Assert.assertTrue(true);
        	 logger.info(" Warning message - 'Password confirmation does not match password!' should be displayed under 'Password Confirm' field");
        	 logger.info("Test-Case 24 is PASSED!");
          }
 	             
          else
            //{      
                  
                  Assert.assertTrue(false);
                //  logger.info("NEW Account creation is not sucssessful");  //"NEW Account creation is not sucssessful"
               // logger.info("Test-Case 001 is FAILED!");    
   	  
}









@Test
public  void RegistrationTest26() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	     
}
    
    	  
@Test
public  void RegistrationTest27() throws IOException, InterruptedException{	  
//C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE
          RegistrationPage RP=new RegistrationPage(driver);
	      Thread.sleep(3000);
	      RP.setMyAccount(); 
	      Thread.sleep(3000);               //color content   #account > div:nth-child(2) > label
	      RP.setRegiopt();
	     

    } 





    }

                 /*1. Click on 'My Account' Dropmenu
                   2. Click on 'Login' option (Validate ER-1)
                   3. Enter valid email address into the 'E-Mail Address' field - <Refer Test Data>
                   4. Enter valid password into the 'Password' field - <Refer Test Data>
                   5. Click on 'Login' button (Validate ER-2)*/



