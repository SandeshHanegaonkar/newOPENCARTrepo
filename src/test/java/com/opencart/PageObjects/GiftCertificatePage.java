package com.opencart.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.opencart.TestCases.BaseClass;

public class GiftCertificatePage extends BaseClass {

	@FindBy(id="input-to-name")
	WebElement RecipientsName;
	
	
	
	
	@FindBy(id="input-to-email")
	WebElement RecipientEmail;
	
	
	
	
	@FindBy(id="input-from-name")
	WebElement YourName;
	
	public void setYourName() {
	YourName.sendKeys("");;
	}
	
	@FindBy(id="input-from-email")
	WebElement YourEmail;
	public void setYourEmail() {
		YourEmail.sendKeys("");;
		}
	
	
	@FindBy(css="input[value='7']")
	WebElement BirthdayGift;
	public void setBirthdayGift() {
		BirthdayGift.sendKeys("");;
		}
	
	
	
	@FindBy(css="input[value='6']")
	WebElement ChristmasGift;
	public void setChristmasGift() {
		ChristmasGift.sendKeys("");;
		}
	
	
	
	
	@FindBy(css="input[value='8']")
	WebElement GeneralGift;
	public void setGeneralGift() {
		GeneralGift.sendKeys("");;
		}
	
	
	
	@FindBy(id="input-message")
	WebElement Message;
	public void setMessage() {
		Message.sendKeys("");;
		}
	
	
	
	@FindBy(id="input-amount")
	WebElement Amount;
	public void setAmount() {
		Amount.sendKeys("");;
		}
	
	
	
	
	
	@FindBy(css="input[value='1'][name='agree']")
	WebElement AgreeCheckBox;
	public void setAgreeCheckBox() {
		AgreeCheckBox.sendKeys("");;
		}
	
	
	
	@FindBy(css="input[value='Continue']")
	WebElement ContinueSubmit;
	public void setContinueSubmit() {
		ContinueSubmit.sendKeys("");
		}

	
}
