package org.Utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class AppiumUtils {
	

	public AppiumDriverLocalService service;
	
	public double getFormattedAmount(String Amount) {
		Double price=Double.parseDouble(Amount.substring(1));
		return price;
		
	}
	
	public void waitForElementToAppear(WebElement element, AppiumDriver driver) {
		
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.attributeToBe(element, "text", "Cart"));
		  
	}
	
	public AppiumDriverLocalService startAppiumServer(String ipAddress, int port) {
		
		service = new AppiumServiceBuilder()
				.withIPAddress(ipAddress)
				.usingPort(port)
				.build();
		service.start();
		
		return service;
	}
	
	
	public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {

	    // convert json file content into json string
	    String jsonContent = Files.toString(
	            new File(jsonFilePath), StandardCharsets.UTF_8);

	    tools.jackson.databind.ObjectMapper mapper = new tools.jackson.databind.ObjectMapper();

	    List<HashMap<String, String>> data =
	            mapper.readValue(jsonContent,
	                    new tools.jackson.core.type.TypeReference<List<HashMap<String, String>>>() {});

	    return data;
	}
	
	
	public String getScreenShotPath(String testCaseName, AppiumDriver driver) throws IOException {
	    
	    File source = driver.getScreenshotAs(OutputType.FILE);
	    
	    String destinationFile = System.getProperty("user.dir") 
	            + "/reports/" + testCaseName +getTimeStamp()+ ".png";
	    
	    FileUtils.copyFile(source, new File(destinationFile));
	    
	    return destinationFile;
	    //capture and place in folder //2.extent report pick file and attach to report 
	    
	}
	
	public static String getTimeStamp() {
	    return LocalDateTime.now()
	            .format(DateTimeFormatter.ofPattern("yyyy_MM_dd_HHmmss"));
	}

}
