package org.pageObjects.android;

import java.util.List;

import org.Utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

//Grandparent appiumutils ->AndroidActions->PrdouctCatalog--Mutil-levelinheritance
public class ProductCatalog extends AndroidActions {
	
	AndroidDriver driver;

	public ProductCatalog(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	public void addItemToCartByIndex(int index) {
		
		addtoCart.get(index).click();
	}
	
	public CartPage goToCartPage() throws InterruptedException {
		cart.click();
		Thread.sleep(4000);
		return new CartPage(driver);
		
	}
	
	
	//Encapsulation all webelement maek it as private so that directly we can not access outside the scope of current class we can access action methods in test cases as public 
	@AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
	private List<WebElement> addtoCart;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	private WebElement cart;
	

}
