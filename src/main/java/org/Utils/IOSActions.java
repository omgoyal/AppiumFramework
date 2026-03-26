package org.Utils;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

public class IOSActions extends AppiumUtils {
	
	public IOSDriver driver;
	
	
	public IOSActions(IOSDriver driver) {
	
		this.driver=driver;
		
	}
	

	
     public void IOSLongPressTest() {
		
		driver.findElement(AppiumBy.accessibilityId("Steppers")).click();
		WebElement element=driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label=='Increment'`][3]"));
		Map<String,Object> params= new HashMap<>();
		params.put("element", ((RemoteWebElement)element).getId());
		params.put("duration",5);
		driver.executeScript("mobile:touchAndHold", params);
	}
	
public void longPressAction(WebElement element) {
		
	Map<String,Object> params= new HashMap<>();
	params.put("element", ((RemoteWebElement)element).getId());
	params.put("duration",5);
	driver.executeScript("mobile:touchAndHold", params);
	}
	
	public void scrollToEndAction() {
		
		boolean canScrollMore;
		do
		{ canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
		    "left", 100, "top", 100, "width", 200, "height", 200,
		    "direction", "down",
		    "percent", 1.0
		));
		
		}while(canScrollMore);
	}
	
	public void scrolltoWebElement(WebElement element) {
		
		Map<String, Object> params= new HashMap<>();
		params.put("element", ((RemoteWebElement)element).getId());
		params.put("direction", "down");
		driver.executeScript("mobile:scroll", params);
	}
	
	
	public void swipeAction(WebElement element, String direction) {
		Map<String,Object> params1= new HashMap<String, Object>();
		params1.put("direction", direction);
		//params1.put("element",(RemoteWebElement)ele).getId());
		driver.executeScript("mobile:swipe", params1);
	}
	
	
	

}
