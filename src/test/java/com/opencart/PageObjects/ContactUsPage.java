package com.opencart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

public class ContactUsPage extends BaseClass {

	
	
	
	
	public ContactUsPage(WebDriver rdriver) {
		 driver=rdriver;
	      PageFactory.initElements(rdriver,this);
	}

	public void setYourName_ContactUs() {
	WebElement YourName_ContactUs =driver.findElement(By.id("input-name"));	
	YourName_ContactUs.sendKeys("");
	}
	
	
	public void setEmail_ContactUs() {
	WebElement Email_ContactUs =driver.findElement(By.id("input-email"));	
	Email_ContactUs.sendKeys("");
	}
	
	
	public void setEnquiry_ContactUs() {
	WebElement Enquiry_ContactUs =driver.findElement(By.id("input-enquiry"));	
	Enquiry_ContactUs.sendKeys("");
	}
	
	
	
	public void setcontinueBtn_ContactUs() {
	WebElement continueBtn_ContactUs =driver.findElement(By.cssSelector("input[value='Submit']"));
	continueBtn_ContactUs.click();
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
