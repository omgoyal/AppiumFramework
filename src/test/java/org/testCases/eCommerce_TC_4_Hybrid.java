package org.testCases;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.TestUtils.AndroidBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pageObjects.android.CartPage;
import org.pageObjects.android.FormPage;
import org.pageObjects.android.ProductCatalog;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class eCommerce_TC_4_Hybrid extends AndroidBaseTest {
	
	@BeforeMethod
	public void preSetup() {
		//set screen to homepage
		  
		//options.setCapability("appPackage","com.androidsample.generalstore");
		//options.setCapability("appActivity","com.androidsample.generalstore.MainActivity");
		
		  ((AndroidDriver) driver).terminateApp("com.androidsample.generalstore");
		    ((AndroidDriver) driver).activateApp("com.androidsample.generalstore");
	}
	
	
	
	//This method is used for passing data as a dataprivder
	@Test(dataProvider="getDataViaDataProvider")
	public void Fillform(String name, String gender, String country) throws InterruptedException {
		
		FormPage formpage=new FormPage(driver);
		formpage.setNameField(name);
		formpage.setGender(gender);
		
		formpage.setCountrySelection(country);
		ProductCatalog productcatalog=formpage.submitForm();
		
		//ProductCatalog productcatalog=new ProductCatalog(driver);
		productcatalog.addItemToCartByIndex(0);
		productcatalog.addItemToCartByIndex(0);
		CartPage cartpage=productcatalog.goToCartPage();
	
		Thread.sleep(2000);
		
	   //WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
	  // By toolbarTitle = By.id("com.androidsample.generalstore:id/toolbar_title");
	  // wait.until(ExpectedConditions.attributeToBe(toolbarTitle, "text", "Cart"));
	   double sum=cartpage.getProductSum();
	   double displayformattedsum= cartpage.getTotalAmountDisplayed();
	  Assert.assertEquals(displayformattedsum, sum);
	  cartpage.acceptTermConditions();
	  cartpage.submitOrder();
	  
	  
	}

	//This method is used passing data via json
@Test(dataProvider="getDataViaJson", groups= {"Smoke"})	
public void Fillform(HashMap<String,String>input) throws InterruptedException {
		
		FormPage formpage=new FormPage(driver);
		formpage.setNameField(input.get("name"));
		formpage.setGender(input.get("gender"));
		
		formpage.setCountrySelection(input.get("country"));
		ProductCatalog productcatalog=formpage.submitForm();
		
		//ProductCatalog productcatalog=new ProductCatalog(driver);
		productcatalog.addItemToCartByIndex(0);
		productcatalog.addItemToCartByIndex(0);
		CartPage cartpage=productcatalog.goToCartPage();
	
		Thread.sleep(2000);
		
	   //WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
	  // By toolbarTitle = By.id("com.androidsample.generalstore:id/toolbar_title");
	  // wait.until(ExpectedConditions.attributeToBe(toolbarTitle, "text", "Cart"));
	   double sum=cartpage.getProductSum();
	   double displayformattedsum= cartpage.getTotalAmountDisplayed();
	  Assert.assertEquals(displayformattedsum, sum);
	  cartpage.acceptTermConditions();
	  cartpage.submitOrder();
	  
	  
	}
	
	@DataProvider
	public Object[][] getDataViaJson() throws IOException {
	
		
	List<HashMap<String,String>>	data=getJsonData(System.getProperty("user.dir")+"//src//test//java//org//TestData//ecommerce.json");
	return new Object[][] {{data.get(0)},{data.get(1)}};
	
	
	}
	
	@DataProvider
	public Object[][] getDataViaDataProvider() throws IOException {
	
		
	
	
	return new Object[][] {{"Om Shanker goyal","female","Argentina"},{"Rahul Kumar","male","India"}};
	}

}
