package com.FireFlink.SeleniumFrameworkDesign;

import org.testng.annotations.Test;

import com.FireFlink.SeleniumFrameworkDesign.test.BaseTest;
import com.FireFlink.SeleniumFrameworkDesign.test.Retry;

public class ErrorValidation extends BaseTest {
	
@Test (groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
public void loginErrorValidation() {
	String productName = "ZARA COAT 3";
	String Email="mpaditya55@gmail.com";
	String pass="Aditya@898941";
	landingPage.loginToApplication(Email,pass);
	//Assert.assertEquals("Incorrect email or password", landingPage.errorValidation());
	tearDown();
     }
}
