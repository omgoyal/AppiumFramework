package org.testCases;

import java.time.Duration;

import org.TestUtils.AndroidBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class eCommerce_TC_2 extends AndroidBaseTest {
	
	@Test
	public void Fillform_Positive_Flow() throws InterruptedException {
		
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Om Shanker");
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
	   
	   driver.findElement(
			    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))" +
			        ".scrollIntoView(new UiSelector().text(\"Jordan 6 Rings\"));"
			    ));
	   
	   int productcount=driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
	   
	   for(int i=0;i<productcount;i++) {
		   
		  String actualproducttext=driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
	   
		  System.out.println(actualproducttext);
		  if(actualproducttext.equalsIgnoreCase("Jordan 6 Rings")) {
			  driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
			 
		  }
	   }
	   driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
	   
	   
	   WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(5));
	   wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
	  String addcartproductname= driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
	  
	  Assert.assertEquals(addcartproductname, "Jordan 6 Rings");
	   
	  

	  
	  Thread.sleep(5000);
	}
	
	
	
	@Test
	public void Fillform_Error_Validation() throws InterruptedException {
		
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Om Shanker");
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
	   
	   driver.findElement(
			    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))" +
			        ".scrollIntoView(new UiSelector().text(\"Jordan 6 Rings\"));"
			    ));
	   
	   int productcount=driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
	   
	   for(int i=0;i<productcount;i++) {
		   
		  String actualproducttext=driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
	   
		  System.out.println(actualproducttext);
		  if(actualproducttext.equalsIgnoreCase("Jordan 6 Rings")) {
			  driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
			 
		  }
	   }
	   driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
	   
	   
	   WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(5));
	   wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
	  String addcartproductname= driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
	  
	  Assert.assertEquals(addcartproductname, "Jordan 6 Rings");
	   
	  

	  
	  Thread.sleep(5000);
	}

}
