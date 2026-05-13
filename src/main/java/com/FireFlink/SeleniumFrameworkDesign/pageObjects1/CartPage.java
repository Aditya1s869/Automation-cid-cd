package com.FireFlink.SeleniumFrameworkDesign.pageObjects1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.FireFlink.SeleniumFrameworkDesign.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (css=".cart h3")
	List <WebElement> cartProducts;
	
	@FindBy (css=".totalRow button") 
	WebElement checkoutButton;
	
	
	
	public Boolean verifyTheCartProduct(String productName) {
		
		
		return cartProducts.stream().anyMatch(p -> p.getText().equalsIgnoreCase(productName));
		}
	public CheckOutPage checkout() {
		checkoutButton.click();
		
		return new CheckOutPage(driver);
	}
	

}
