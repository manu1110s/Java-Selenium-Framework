package seleniumFrameworkOne.stepDefinitions;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import seleniumFrameworkOne.pageobjects.Cartpage;
import seleniumFrameworkOne.pageobjects.LandingPage;
import seleniumFrameworkOne.pageobjects.OrderConfirmationPage;
import seleniumFrameworkOne.pageobjects.OrderPage;
import seleniumFrameworkOne.pageobjects.ProductsPage;
import seleniumFrameworkOne.testComponents.BaseTest;

public class StepDefinitionImp extends BaseTest {
	
	public LandingPage landingPage;
	public ProductsPage productsPage;
	public Cartpage cartPage;
	public List<String> itemsToAdd ;
	public OrderPage orderPage ;
	public OrderConfirmationPage orderConfirmationPage;
	
	@Given("user is on the Landing Page of Ecommerce website")
	public void user_Is_OnLanding_Page() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given("^Login with username (.+) and password (.+)$")
	public void login_With_UserName_Password(String email,String password)
	{
		productsPage = landingPage.login(email, password);
	}
	
	@When("^user adds product1 (.+) and product2 (.+) to cart$")
	public void addProucts_ToCart(String productName1, String productName2 )
	{
		String[] items = { productName1, productName2 };
		itemsToAdd = Arrays.asList(items);
		productsPage.addProductsToCard(itemsToAdd);
	}
	
	 @And("user Checksout to the Cart page and verifies the added products in cartpage")
	 public void userChecksOut_ToCartPage_N_VerifiesAddedProducts_InCartPage()
	 {
		cartPage = productsPage.goToCartPage();
		boolean bool = cartPage.matchesAddedItems(itemsToAdd);
		System.out.println(bool);
		Assert.assertTrue(bool);
	 }
	 
	 @And("^user selects country (.+) on order page and Submits order$")
	 public void userSelectsCountry_N_SubmitsOrder(String country) throws InterruptedException
	 {
		orderPage = cartPage.goToCheckOutPage();
		orderPage.selectCountry(country);
		orderConfirmationPage = orderPage.placeOrder();
	 }
	 
	 @Then("{string} message is displayed on order confirmation page")
	 public void confirmation_Message_is_Displayed(String expectedMessage) 
	 {
		String confirmationMessage = orderConfirmationPage.getConfirmationMessage();
		System.out.println(confirmationMessage);
		Assert.assertTrue(confirmationMessage.toLowerCase().equalsIgnoreCase(expectedMessage));
		driver.close();
	 }
	 
	 @Then("{string} message is displayed")
	 public void error_message_is_displayed(String expectedErrorMessage) {
		 String actualErrorMessage = landingPage.getLoginErroMessag3e();
	     Assert.assertEquals(actualErrorMessage, expectedErrorMessage);
	     driver.close();
	 }


}
