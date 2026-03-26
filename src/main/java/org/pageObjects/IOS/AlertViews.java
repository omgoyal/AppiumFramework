package org.pageObjects.IOS;

import org.Utils.IOSActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class AlertViews extends IOSActions {
	
	IOSDriver driver;

	public AlertViews(IOSDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	
	public void fillTextLabel(String name) {
		
		textEntryMenu.click();
		textBox.sendKeys(name);
		acceptPopup.click();
		
	}
	
	public String getConfirmMessage() {
		confirmMenuItem.click();
		return conifrmMesage.getText();
		
	}
	
	@iOSXCUITFindBy(accessibility="Alert Views")
	private WebElement alertViews;
	
	@iOSXCUITFindBy(iOSClassChain="//XCUIElementTypeStaticText[@name='Text Entry']")
	private WebElement textEntryMenu;
     
	
	@iOSXCUITFindBy(iOSNsPredicate="type=='XCUIElementTypeStaticText' AND value=='Confirm / Cancel'")
	private WebElement confirmMenuItem;
	
	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeCell")
	private WebElement textBox;
	
	@iOSXCUITFindBy(accessibility="OK")
	private WebElement acceptPopup;
	
	@iOSXCUITFindBy(iOSNsPredicate="name [BEGINWITH[c] 'A message'")
	private WebElement conifrmMesage;
	
	@iOSXCUITFindBy(iOSNsPredicate="label=='Confirm'")
	private WebElement submit;

}
