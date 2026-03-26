package org.pageObjects.IOS;

import org.Utils.IOSActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomePage extends IOSActions {
	
	IOSDriver iosdriver;
	
	public HomePage(IOSDriver driver) {
		super(driver);
		this.iosdriver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		
	}
	
	public AlertViews selectAlertViews() {
		alertviews.click();
		return new AlertViews(driver);
	}
	
	@iOSXCUITFindBy(accessibility="Alert Views")
	private WebElement alertviews;

}
