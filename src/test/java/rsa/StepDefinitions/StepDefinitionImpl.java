package rsa.StepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rsa.TestComponents.BaseTest;
import rsa.pageobjects.CartPage;
import rsa.pageobjects.CheckoutPage;
import rsa.pageobjects.ConfirmationPage;
import rsa.pageobjects.LandingPage;
import rsa.pageobjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest{
	
	public LandingPage lp;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;

	@Given ("I landed on Ecommerce page")
	public void i_landed_on_Ecommerce_page() throws IOException
	{
		lp=launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		productCatalogue=lp.loginApplication(username,password);	
	}
	
	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_Cart(String productName) throws InterruptedException
	{
		System.out.println("I m adding to Cart........ from BDD");
		List<WebElement> products=productCatalogue.getProductsList();
		productCatalogue.addProductToCart(productName);
	}
	
	@And("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName)
	{
		CartPage cartpage=productCatalogue.goToCartPage();
		Boolean match=cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartpage.goToCheckout();
		checkoutPage.selectCountry("india");
		confirmationPage=checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string)
	{
		String confirmMessage=confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.quit();
	}
	
	@Then("{string} message is displayed")
	public void message_is_displayed(String string) {
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertEquals(string, lp.getErrorMessage());
		driver.quit();
	}

}
