package com.FireFlink.SeleniumFrameworkDesign.pageObjects1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.FireFlink.SeleniumFrameworkDesign.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy (id="userEmail")
	WebElement UserEmail;
	
	@FindBy (id="userPassword")
	WebElement UserPassword;
	
	@FindBy (id="login")
	WebElement login;
	
	@FindBy (xpath="//div[@aria-label='Incorrect email or password']")
	WebElement errorMessage;
	
	
	public ProductCatalogue loginToApplication(String Email,String Password) {
		UserEmail.sendKeys(Email);
		UserPassword.sendKeys(Password);
		login.click();
		return new ProductCatalogue(driver);
		
	}
	
	public void goToLanding() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public String errorValidation() {
		
		waitForWebElementToAppear(errorMessage);
	   String	em=errorMessage.getText();
	   
	   return em;
	}


}
