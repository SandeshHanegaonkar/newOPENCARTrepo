package com.opencart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

public class NewsLetterSubScriptionPage extends BaseClass {

	
public NewsLetterSubScriptionPage(WebDriver rdriver) {
	 driver=rdriver;
     PageFactory.initElements(rdriver,this);
	}



public void setNewsLetterLink() {
WebElement NewsLetterLink=driver.findElement(By.cssSelector("div[id='account-account'] ul:nth-child(4) li:nth-child(1) a:nth-child(1)"));
NewsLetterLink.click();	
	}



public void setNewsLetterBackBtn() {
WebElement NewsLetterBackBtn=driver.findElement(By.cssSelector("a[class='btn btn-default']"));
NewsLetterBackBtn.click();	
}


public void setNewsLetterContinueBtn() {
WebElement NewsLetterContinueBtn=driver.findElement(By.cssSelector("input[value='Continue']"));
NewsLetterContinueBtn.click();	
}





public void setNewsLetterNO() {
WebElement NewsLetterNO=driver.findElement(By.cssSelector("input[value='0']"));
NewsLetterNO.click();	
}


public void setNewsLetterYES() {
WebElement NewsLetterYES=driver.findElement(By.cssSelector("input[value='1']"));
NewsLetterYES.click();	
}
	
}
