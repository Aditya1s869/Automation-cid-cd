package com.FireFlink.SeleniumFrameworkDesign.AbstractComponent;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.FireFlink.SeleniumFrameworkDesign.pageObjects1.CheckOutPage;

public class OrderPage {

	WebDriver driver;
	public OrderPage(WebDriver driver) {
		super();
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (css=".cart h3")
	List <WebElement> cartProducts;
	
	@FindBy (css="tr td:nth-child(3)") 
	List<WebElement> productNames  ;
	
	
	
	public Boolean verifyTheOrderDisplay(String productName) {
		
		
		return productNames.stream().anyMatch(p -> p.getText().equalsIgnoreCase(productName));
		}
	
	


}
