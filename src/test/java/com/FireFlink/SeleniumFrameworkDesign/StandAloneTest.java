package com.FireFlink.SeleniumFrameworkDesign;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.FireFlink.SeleniumFrameworkDesign.AbstractComponent.OrderPage;
import com.FireFlink.SeleniumFrameworkDesign.pageObjects1.CartPage;
import com.FireFlink.SeleniumFrameworkDesign.pageObjects1.CheckOutPage;
import com.FireFlink.SeleniumFrameworkDesign.pageObjects1.ConfirmationPage;
import com.FireFlink.SeleniumFrameworkDesign.pageObjects1.LandingPage;
import com.FireFlink.SeleniumFrameworkDesign.pageObjects1.ProductCatalogue;
import com.FireFlink.SeleniumFrameworkDesign.test.BaseTest;

public class StandAloneTest extends BaseTest {
	
//	String productName = "ZARA COAT 3";
//	String Email="mpaditya55@gmail.com";
//	String pass="Aditya@898941";
	
	@Test (dataProvider="getData",groups="purchaseOrder")
	public void submitOrder(HashMap <String,String> input) throws IOException
	{
		String CountryName="India";
		ProductCatalogue productCatalogue=landingPage.loginToApplication(input.get("Email"),input.get("Pass"));
		List <WebElement> products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		productCatalogue.goToCartPage();
	    CartPage cartPage=new CartPage(driver);
	    Boolean match=cartPage.verifyTheCartProduct(input.get("productName"));
		Assert.assertTrue(match);
		cartPage.checkout();
		CheckOutPage checkoutpage=new CheckOutPage(driver);
		checkoutpage.selectCountry(CountryName);
		checkoutpage.submitOrder();
	    ConfirmationPage confirm=new ConfirmationPage(driver);
		String ConfirmMessage=confirm.confirmationmessage();
		Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		}
	@Test (dependsOnMethods= {"submitOrder"})
	public void orderHistoryTest(String Email,String Pass,String productName) {
		ProductCatalogue productCatalogue=landingPage.loginToApplication(Email,Pass);
		OrderPage orderPage=productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.verifyTheOrderDisplay(productName));
		
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
//		HashMap<String, String> map=new HashMap();
//		map.put("Email","mpaditya55@gmail.com");
//		map.put("Pass","Aditya@898941");
//		map.put("productName","ZARA COAT 3");
//		
//		HashMap<String, String> map1=new HashMap();
//		map1.put("Email","testAdmin1234@gmail.com");
//		map1.put("Pass","Aditya@898941");
//		map1.put("productName","ADIDAS ORIGINAL");
		
		List<HashMap<String, String>> data = getJsonDataToMap(
		        System.getProperty("user.dir")
		        + "\\src\\test\\java\\data\\PurchaseOrder.json"
		);

		return new Object[][] {
		        { data.get(0) },
		        { data.get(1) }
		};
	}
	
	public   File getScreenshot(String TestCaseName) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source =ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty(("user.dir")+"//reports//"+TestCaseName+".png"));
		FileUtils.copyFile(source, file);
		return file;
	}
	
	

}
