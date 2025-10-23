package com.opencart.TestCases;

//import java.io.File;
//import java.io.IOException;

//		import org.apache.commons.io.FileUtils;

//import java.time.Duration;

//import org.apache.log4j.PropertyConfigurator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.testng.annotations.AfterClass;
import org.testng.annotations.*;

import com.opencart.Utilities.ReadConfig;
//import org.openqa.selenium.firefox.FirefoxDriver;
  public class BaseClass {
	  	  
	//Create instance of BaseClassChromeOptions Class
	//	ChromeOptions handlingSSL = new ChromeOptions();
	  public static WebDriver driver;
	ReadConfig readConfig=new ReadConfig();
	public String BaseURL=readConfig.getApplicationURL();
	public String  ChromePath=readConfig.ChromePath();
	public String  FireFoxPath=readConfig.FireFoxPath();
	public String  IePath=readConfig.getIePath();
	//http://demo.opencart.com/  
	//public static WebDriver driver;
 // public static org.apache.logging.log4j.Logger logger;
    public static Logger logger = LogManager.getLogger();

  //  @Parameters("Browsers")
    @BeforeClass
   // public void setup()
	public void setup () throws InterruptedException
	             {
	
 //   System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//Drivers//chromedriver.exe");
	
    	System.setProperty("webdriver.chrome.driver",ChromePath);
		      ChromeOptions options = new ChromeOptions();
		      options.setAcceptInsecureCerts(true);
		      driver = new ChromeDriver(options);
		      driver.manage().window().maximize();
		   //   driver.get("https:community.cloudflare.com/t/cloudflare-and-selenium-chromium/268250");
		     // https://community.cloudflare.com/t/cloudflare-and-selenium-chromium/268250
		    //	WebElement cloudflare=driver.findElement(By.cssSelector("#fbMan1 > div > label > input[type=checkbox]"));//.#fbMan1 > div > label > input[type=checkbox]
		    //	Thread.sleep(5000);
		    //	cloudflare.click();
		    	//   ChromeOptions options = new ChromeOptions();

		      // C:/ECLIIPSSE-WORKSPACE/OPENCART_ECOMMERCE_LOCALHOST/Drivers/chromedriver.exe
		      //  C:/ECLIIPSSE-WORKSPACE/OPENCART_ECOMMERCE_LOCALHOST/Drivers/chromedriver.exe
    
			  // options.addArguments("user-agent=Your User Agent String Here");
			        
			     //   WebDriver driver = new ChromeDriver(options);
			        
			        // Navigate to the target URL
			       // driver.get("http://demo.opencart.com/");
		    	try{
		    		driver.get("http://localhost/opencart/upload/");
		    		//BaseURL
		    	
		    //	driver.switchTo().frame(1).close();
		    //	driver.switchTo().frame(0);
		       // driver.navigate().refresh();
		    	//driver.navigate().refresh();
		       Thread.sleep(100);
		       }
		    	catch (Exception e) {
		            e.printStackTrace();
		    	}
		    	//finally {}
	           logger = LogManager.getLogger("OPENCART_ECOMMERCE_LOCALHOST");    
	             
	             }
  
 /*      @AfterClass
    
	   public void tearDown() throws InterruptedException
	             {
		   Thread.sleep(3000);
           driver.quit();
	              
	               } */
                           
/*  public static  void CaptureScreen(WebDriver driver, String tname) throws IOException
     {
	  TakesScreenshot ts=(TakesScreenshot) driver;
    
		File source=ts.getScreenshotAs(OutputType.FILE);
        File target=new File(System.getProperty("user.dir")+"/Screenshots/"+tname+".png");
        FileUtils.copyFile(source,target);
      
        System.out.println("Screenshot taken");
  
        }    */
  
  }
