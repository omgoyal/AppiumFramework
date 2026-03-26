package org.testCases;

import org.TestUtils.AndroidBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;

public class eCommerce_TC_1 extends AndroidBaseTest {
	
	
	@BeforeMethod
	public void preSetup() {
		//set screen to homepage
		 
		options.setCapability("appPackage","com.androidsample.generalstore");
		options.setCapability("appActivity","com.androidsample.generalstore.MainActivity");
		
		/*Activity activity =new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
		//driver.startActivity(activity);
		((JavascriptExecutor)driver).executeScript("mobile: startActivity",
				ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));*/
	}
	
	

	@Test
	public void Fillform_Error_Validation() throws InterruptedException {
		
		//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Om Shanker");
		//driver.hideKeyboard();//to close keyboard which is open in mobile
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
		
		driver.findElement(
			    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))" +
			        ".scrollIntoView(new UiSelector().text(\"Argentina\"));"
			    ));
		
		driver.findElement(
				By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Argentina']")).click();
	
	   driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
	   
	   
	   
	   //toast message handle 
	  String actualtoastmessage= driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
	
	  Assert.assertEquals(actualtoastmessage,"Please  your name");
	  
	  Thread.sleep(5000);
	}
	
	@Test
	public void Fillform_Positive_flow() throws InterruptedException {
		
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Om Shanker");
		driver.hideKeyboard();//to close keyboard which is open in mobile
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
		
		driver.findElement(
			    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))" +
			        ".scrollIntoView(new UiSelector().text(\"Argentina\"));"
			    ));
		
		driver.findElement(
				By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Argentina']")).click();
	
	   driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
	   
	   
	   
	   //toast message handle 
	  Assert.assertTrue(driver.findElements(By.xpath("(//android.widget.Toast)[1]")).size()<1);
	
	  
	  Thread.sleep(5000);
	}
	

}
