package com.FireFlink.SeleniumFrameworkDesign.pageObjects1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.FireFlink.SeleniumFrameworkDesign.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
     WebDriver driver;
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy (css="input[placeholder='Select Country']")
	WebElement countryDropdown;
	
	@FindBy (xpath="//button[contains(@class,'ta-item')][2]")
	WebElement selectCountry;
	
	
	@FindBy (css=".actions a.btnn")
	WebElement placeOrder;
	
	By results= By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(countryDropdown,countryName).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();
		
		
	}
	
	public void submitOrder() {
		placeOrder.click();
		new ConfirmationPage(driver);
	}
	
	

}
