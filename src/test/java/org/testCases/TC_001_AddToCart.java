package org.testCases;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.androidUtils.BaseClass;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.pageElements.HomePage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;

public class TC_001_AddToCart extends BaseClass {

	@DataProvider
	public Object[][] getDataObject() throws IOException {
		List<HashMap<String, String>> data = getData("/src/test/resources/TestData.json");
		return new Object[][] { { data.get(0) } };
	}

	@Test(dataProvider = "getDataObject")
	public void addToCartaProduct(HashMap<String, String> input) {
		boolean found = false;
		String expProd = input.get("expectedKey");

		HomePage page = new HomePage(driver);
		try {
			page.getSelectEng().click();
		} catch (Exception e) {
			System.out.println("elment not found, continuing the test");
		}
		page.getCnteBtn().click();
		page.getSkipSignInBtn().click();
		page.getSerachBarClk().click();
		page.getSerachTxt().sendKeys(input.get("searchKey"));
		((JavascriptExecutor) driver).executeScript("mobile: performEditorAction", ImmutableMap.of("action", "Go"));

		while (!found) {
			List<WebElement> prodName = page.getProdName();
			for (WebElement webElement : prodName) {
				String actProd = webElement.getText().toLowerCase();
				System.out.println("Act Prod Name : " + actProd);
				if (actProd.contains(expProd.toLowerCase())) {
					webElement.click();
					found = true;
					break;
				}
			}
			if (!found) {
				try {
					driver.findElement(AppiumBy
							.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));
				} catch (Exception e) {
					System.out.println("Scrolled to end of the page");
				}
			}
		}
		WebElement addToCartButton = driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().resourceId(\"add-to-cart-button\"))"));
		addToCartButton.click();
		page.getCartPage().click();
		String price = page.getProdPrice().getText().split(":")[1].trim();
		System.out.println("Price of the Product : " + price);
		Assert.assertEquals(price, "Mani");
	}

}
