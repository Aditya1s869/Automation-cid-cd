package com.FireFlink.SeleniumFrameworkDesign.test;

import java.awt.Dimension;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.FireFlink.SeleniumFrameworkDesign.pageObjects1.LandingPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import data.DataReader;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingPage;
	
	
	public WebDriver initializeDriver() throws IOException {
		
		Properties prop=new Properties();
		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\Resources\\Global.properties");
		prop.load(file);
	String browserName=System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("Browser");
		
		
		if(browserName.contains("chrome")) {
			ChromeOptions options=new ChromeOptions();
			browserName.contains("headless");
			options.addArguments("headless=new");
			WebDriverManager.chromedriver().setup();
		    driver = new ChromeDriver(options);
		   // driver.manage().window().setSize(new org.openqa.selenium.Dimension(1440,921));
		}
		
		else if(browserName.equalsIgnoreCase("Firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
		
		else if(browserName.equalsIgnoreCase("Edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
	
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
     return driver;
   }
	@BeforeMethod
	public LandingPage launchApplication() throws IOException {
		driver=initializeDriver();
		landingPage=new LandingPage(driver);
		landingPage.goToLanding();
		return landingPage;
	}
	@AfterMethod
	public void tearDown() {
		driver.close();
	}
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {

        // Read JSON file into String
        String jsonContent = FileUtils.readFileToString(
                new File(filePath),
                "UTF-8");
         ObjectMapper mapper=new ObjectMapper();
         
         List <HashMap <String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
        return data;
    }
	
}
