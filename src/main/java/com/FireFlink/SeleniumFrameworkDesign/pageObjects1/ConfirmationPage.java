package com.FireFlink.SeleniumFrameworkDesign.pageObjects1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.FireFlink.SeleniumFrameworkDesign.AbstractComponent.AbstractComponent;



public class ConfirmationPage extends AbstractComponent {

	WebDriver driver;
	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (css=".hero-primary")
	WebElement confirmationMsg;
	
	
	
	
	public String confirmationmessage() {
		return confirmationMsg.getText();
	}
	
}
