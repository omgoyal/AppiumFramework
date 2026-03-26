package org.pageObjects.android;

import org.Utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions {
	
	AndroidDriver driver;
	
	//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Om Shanker");
	//driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
	
	public FormPage(AndroidDriver driver) {
		super(driver);//Call parent class constructor
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	//Action methods
	public void setNameField(String name) {
		nameField.sendKeys(name);
	    driver.hideKeyboard();
		}
	
	public void setGender(String gender) {
		
		if(gender.contains("female")) {
			femaleoption.click();
		}else {
			maleoption.click();
			
		}
	}
	
	public void clickCountryField() {
		countryField.click();	
	}
	
	public void setCountrySelection(String countryname) {
		
		countryField.click();
		scrolltoText(countryname);
		driver.findElement(
				By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='"+countryname+"']")).click();
		
	}
	
	public ProductCatalog submitForm() {
		shopButton.click();
		return new ProductCatalog(driver);
	}
	
	
	
	
	
	
	
	
	
	
	

	//Page factory design pattern
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")
	private WebElement femaleoption;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioMale")
	private WebElement maleoption;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/spinnerCountry")
	private WebElement countryField;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopButton;
	
	

}
