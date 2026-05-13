package com.FireFlink.SeleniumFrameworkDesign.pageObjects1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.FireFlink.SeleniumFrameworkDesign.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent  {
	
	WebDriver driver;

	
	public ProductCatalogue(WebDriver driver) 
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	By ProductsBy=By.cssSelector(".mb-3");
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	By toastMessage=By.cssSelector("#toast-container");
	By disappear=By.cssSelector(".overlay-container");
	
	public List<WebElement> getProductList() {
		
		waitForElementToAppear(ProductsBy);
		
		
		
		
		
		return products;
	}
	
	public WebElement getProductByName(String ProductName) {

		WebElement prod = products.stream()
				.filter(Product -> Product.findElement(By.cssSelector(".card-body h5")).getText().equals(ProductName)).findFirst()
				.orElse(null);

		
		
		return prod;
	}
	
	public void addProductToCart(String ProductName) {
		WebElement prod=getProductByName(ProductName);
		prod.findElement(addToCart).click();
      waitForElementToAppear(toastMessage);
      waitForElementToDisappear(disappear);
		
	}
	
	
	
	

}
