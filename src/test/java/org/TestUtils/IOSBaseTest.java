package org.TestUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.Utils.AppiumUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class IOSBaseTest extends AppiumUtils {
	
	public AppiumDriverLocalService service;
	public IOSDriver driver;
	
	@BeforeClass
	public void ConfigureAppium() throws IOException {
		
		Properties prop= new Properties();
		FileInputStream fis = new FileInputStream(
		        System.getProperty("user.dir") +
		        "//src//main//java//org//Resources//data.properties");
		prop.load(fis);
		
		String ipAddress=prop.getProperty("ipAddress");
		String port=prop.getProperty("port");
		
		service=startAppiumServer(ipAddress,Integer.parseInt(port));
		
		XCUITestOptions options =new XCUITestOptions();
		options.setDeviceName(prop.getProperty("IOSDeviceName"));
		options.setApp(System.getProperty("user.dir")+"//src//test//java//org.resources//Test App3.app");
		//options.setApp("/Users/omgoyal/Desktop/Test App3.app");
		options.setPlatformVersion(prop.getProperty("platformVersion"));
		//Appium>> Web driver agent>IOS Apps
		options.setWdaLaunchTimeout(Duration.ofSeconds(20));
		
		//below lines are for executing real IOS device
		/*
		options.setCapability("xcodeOrgId","xxxxxxxx");
		options.setCapability("xcodeSigningId","iPhone Developer");
		options.setCapability("udid","xxxxxxxx");
		options.setCapability("updateWDABundleId","xxxxxxx");
        */

		driver = new  IOSDriver(service.getUrl(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	
 
	
	@AfterClass
	public void teardown() {
		
		driver.quit();
		service.stop();
	}

}
