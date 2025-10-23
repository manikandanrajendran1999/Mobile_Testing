package org.pageElements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class HomePage {
	AndroidDriver driver;
	
	public HomePage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(accessibility = "Select English")
	private WebElement selectEng;
	
	@AndroidFindBy (id = "in.amazon.mShop.android.shopping:id/continue_button")
	private WebElement cnteBtn;
	
	@AndroidFindBy (id = "in.amazon.mShop.android.shopping:id/skip_sign_in_button")
	private WebElement skipSignInBtn;
	
	@AndroidFindBy (id = "in.amazon.mShop.android.shopping:id/chrome_search_hint_view")
	private WebElement serachBarClk;
	
	@AndroidFindBy (id = "in.amazon.mShop.android.shopping:id/rs_search_src_text")
	private WebElement serachTxt;
	
	@AndroidFindBy (className = "android.widget.TextView")
	private List<WebElement> prodName;
	
	@AndroidFindBy (id = "add-to-cart-button")
	private WebElement addToCartbtn;
	
	@AndroidFindBy (xpath = "//android.widget.Button[@text='Cart']")
	private WebElement cartPage;
	
	@AndroidFindBy (xpath = "//android.view.View[starts-with(@text,'Subtotal')]")
	private WebElement prodPrice;

	public WebElement getSelectEng() {
		return selectEng;
	}

	public WebElement getCnteBtn() {
		return cnteBtn;
	}

	public WebElement getSkipSignInBtn() {
		return skipSignInBtn;
	}

	public WebElement getSerachBarClk() {
		return serachBarClk;
	}

	public WebElement getSerachTxt() {
		return serachTxt;
	}

	public List<WebElement> getProdName() {
		return prodName;
	}

	public WebElement getAddToCartbtn() {
		return addToCartbtn;
	}

	public WebElement getCartPage() {
		return cartPage;
	}

	public WebElement getProdPrice() {
		return prodPrice;
	}
}
