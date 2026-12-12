package seleniumFrameworkOne.tests;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import seleniumFrameworkOne.pageobjects.ProductsPage;
import seleniumFrameworkOne.testComponents.BaseTest;
import seleniumFrameworkOne.testComponents.RetryFailedTests;

public class ErrorValidationTest extends BaseTest {

	@Test(retryAnalyzer = RetryFailedTests.class)
	public void loginErrorValidation() {
		String email = "manohar123@gmail.com";
		String password = "Test@000";
		ProductsPage productsPage = landingPage.login(email, password);
		String actualErrorMessage = landingPage.getLoginErroMessag3e();
		Assert.assertEquals(actualErrorMessage, "Incorrect email or password.");
		System.out.println(actualErrorMessage);
	}
	

	@Test
	public void productsNotFoundValidation() throws IOException, InterruptedException
	{
	String email = "manohar123@gmail.com";
	String password = "Test@123";
	ProductsPage productsPage = landingPage.login(email, password);
	String[] items = { "ADIDAS DUPLICATE", "ZARA COAT 4" };
	List<String> itemsToAdd = Arrays.asList(items);
	Boolean bool = productsPage.addProductsToCard(itemsToAdd);
	Assert.assertEquals(bool, false);	

}
	@Test
	public void simpleTest() {
		String email = "manohar123@gmail.com";
		String password = "Test@000";
		ProductsPage productsPage = landingPage.login(email, password);
		String actualErrorMessage = landingPage.getLoginErroMessag3e();
		Assert.assertEquals(actualErrorMessage, "Incorrect email or password.");
		System.out.println(actualErrorMessage);
		
	}
	

}
