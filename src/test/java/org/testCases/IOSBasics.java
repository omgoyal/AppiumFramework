package org.testCases;

import org.TestUtils.IOSBaseTest;
import org.openqa.selenium.By;
import org.pageObjects.IOS.AlertViews;
import org.pageObjects.IOS.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class IOSBasics extends IOSBaseTest{
	
	
	@Test
	public void IOSBasicTest() {
		
		//Xpath, classname, IOS, iosClassChain, IOSPredicateString, Accesibiltyid, id
		
		HomePage homepage=new HomePage(driver);
		AlertViews alertviews=homepage.selectAlertViews();
		
		
		//xPATH>>xml LANGUAGE>>App source
		
		alertviews.fillTextLabel("hello");
		
		String actualmessage=alertviews.getConfirmMessage();
		
		Assert.assertEquals(actualmessage,"A message should be a short, complete sentence");
		
		
		
	}

}
