package org.pageObjects.android;

import java.util.List;

import org.Utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AndroidActions {
	
	AndroidDriver driver;

	public CartPage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	public List<WebElement> getProductList(){
		
		return productList;
	}
	
	
	
	public double getProductSum() {
		
		 int count= productList.size();
		   double sum=0;
		   
		  for(int i=0;i<count;i++) {
			  String amountstring= productList.get(i).getText();
			   Double  price=Double.parseDouble( amountstring.substring(1));
			     sum=sum+price;
		  }
		  
		  return sum;
	}
	
	
	public Double getTotalAmountDisplayed() {
		return getFormattedAmount(totalAmount.getText());
	}
	
	public void acceptTermConditions() {
		longPressAction(terms);
		acceptButton.click();
	}
	
	public double getFormattedAmount(String amount) {
		Double price =Double.parseDouble(amount.substring(1));
		return price;
	}
	
	public void submitOrder() {
		checkbox.click();
		proceed.click();
		
	}
	
	
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")
	private List<WebElement> productList;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalAmount;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
	private WebElement terms;
	
	@AndroidFindBy(id="android:id/button1")
	private WebElement acceptButton;
	
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
	private WebElement proceed;
	
	@AndroidFindBy(xpath="//android.widget.CheckBox[@text='Send me e-mails on discounts related to selected products in future']")
	private WebElement checkbox;
	
	
	
	
	
	}
	
	

  
