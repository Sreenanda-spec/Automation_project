package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OTPPage {
	@FindBy(xpath = "//a[text()='Log in with a password']")
	private WebElement loginWithPasswordLink;
	
	public OTPPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void loginWithPassword(){
		loginWithPasswordLink.click();
	}
}