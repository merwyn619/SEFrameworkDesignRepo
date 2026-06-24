package rsa.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rsa.TestComponents.BaseTest;
import rsa.TestComponents.Retry;
import rsa.pageobjects.CartPage;
import rsa.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"Error handling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		lp.loginApplication("merwyn619@gmail.com","Iamking00");
		Assert.assertEquals("Incorrect email or password.", lp.getErrorMessage()); 
		
	}
	
	@Test
	public void ProductErrorValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		String productName="ZARA COAT 33";
		ProductCatalogue productCatalogue=lp.loginApplication("merwyn619@gmail.com","Iamking@000");
		List<WebElement> products=productCatalogue.getProductsList();
		productCatalogue.addProductToCart(productName);
		CartPage cartpage=productCatalogue.goToCartPage();
		Boolean match=cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);		
		
	}
	
}
