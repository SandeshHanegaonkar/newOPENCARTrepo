package com.opencart.TestCases;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Cloudflare_Bypass {
	

	//public class CloudflareBypassExample {
	    public static void main(String[] args) {
	        // Set the path for the WebDriver executable
	    	System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//Drivers//chromedriver.exe");
		      ChromeOptions options = new ChromeOptions();

	        
	        options.addArguments("user-agent=Your User Agent String Here");
	        
	        WebDriver driver = new ChromeDriver(options);
	        
	        // Navigate to the target URL
	        driver.get("http://demo.opencart.com/");
	        
	        // Implement waits or interactions as needed

	        // Close the driver
	       // driver.quit();
	    
	}

}
