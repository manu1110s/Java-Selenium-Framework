package seleniumFrameworkOne.tests;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import seleniumFrameworkOne.pageobjects.Cartpage;
import seleniumFrameworkOne.pageobjects.OrderConfirmationPage;
import seleniumFrameworkOne.pageobjects.OrderHistoryPage;
import seleniumFrameworkOne.pageobjects.OrderPage;
import seleniumFrameworkOne.pageobjects.ProductsPage;
import seleniumFrameworkOne.testComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {

	@Test(dataProvider="getData", groups={"Purchase"})
	public void submitOrder(String email, String password) throws IOException, InterruptedException {
//		String email = "manohar123@gmail.com";
//		String password = "Test@123";
		String country = "india";
		ProductsPage productsPage = landingPage.login(email, password);
		String[] items = { "ADIDAS ORIGINAL", "ZARA COAT 3" };
		List<String> itemsToAdd = Arrays.asList(items);
		productsPage.addProductsToCard(itemsToAdd);
		Cartpage cartPage = productsPage.goToCartPage();
		boolean bool = cartPage.matchesAddedItems(itemsToAdd);
		System.out.println(bool);
		Assert.assertTrue(bool);
		OrderPage orderPage = cartPage.goToCheckOutPage();
		orderPage.selectCountry(country);
		OrderConfirmationPage orderConfirmationPage = orderPage.placeOrder();
		String confirmationMessage = orderConfirmationPage.getConfirmationMessage();
		System.out.println(confirmationMessage);
		Assert.assertTrue(confirmationMessage.toLowerCase().equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dataProvider = "getData1", groups= {"Purchase1"})
	public void validateOrderInHistoryPage(HashMap<String,String> data) throws InterruptedException {
//		String email = "manohar123@gmail.com";
//		String password = "Test@123";
		String country = "india";
		ProductsPage productsPage = landingPage.login(data.get("email"), data.get("password"));
		String[] items = { "ADIDAS ORIGINAL", "ZARA COAT 3" };
		List<String> itemsToAdd = Arrays.asList(items);
		productsPage.addProductsToCard(itemsToAdd);
		Cartpage cartPage = productsPage.goToCartPage();
		boolean bool = cartPage.matchesAddedItems(itemsToAdd);
		System.out.println(bool);
		Assert.assertTrue(bool);
		OrderPage orderPage = cartPage.goToCheckOutPage();
		orderPage.selectCountry(country);
		OrderConfirmationPage orderConfirmationPage = orderPage.placeOrder();
		List<String>orderNums =orderConfirmationPage.getOrderNumbers();
		orderNums.stream().forEach(order->System.out.println(order));
		OrderHistoryPage orderHistPage =orderConfirmationPage.goToOrdersHistPage();
		List<String> placeOrderNumbers = orderHistPage.getPlacedOrderNumbers();
		Assert.assertTrue(placeOrderNumbers.equals(orderNums));
		}

	@Test(dataProvider="getData2", groups={"Purchase2"})
	public void submitOrderDuplicate(HashMap<String,String> data) throws IOException, InterruptedException {
//		String email = "manohar123@gmail.com";
//		String password = "Test@123";
		String country = "india";
		ProductsPage productsPage = landingPage.login(data.get("email"), data.get("password"));
		String[] items = { "ADIDAS ORIGINAL", "ZARA COAT 3" };
		List<String> itemsToAdd = Arrays.asList(items);
		productsPage.addProductsToCard(itemsToAdd);
		Cartpage cartPage = productsPage.goToCartPage();
		boolean bool = cartPage.matchesAddedItems(itemsToAdd);
		System.out.println(bool);
		Assert.assertTrue(bool);
		OrderPage orderPage = cartPage.goToCheckOutPage();
		orderPage.selectCountry(country);
		OrderConfirmationPage orderConfirmationPage = orderPage.placeOrder();
		String confirmationMessage = orderConfirmationPage.getConfirmationMessage();
		System.out.println(confirmationMessage);
		Assert.assertTrue(confirmationMessage.toLowerCase().equalsIgnoreCase("Thankyou for the order."));

	}
	@DataProvider
	public Object[][] getData() 
	{
		Object[][] obj = {{"manohar123@gmail.com","Test@123"},{"manohar456@gmail.com","Test@123"}};//object should be initialized always and flower braces inside flower braces will rep object
		// here there are two sets of data
		return obj;
	}
	
	@DataProvider
	public Object[][] getData1() 
	{
		//another way of doing it using HashMap
		HashMap <String,String> map = new HashMap<String,String>();
		map.put("email", "manohar123@gmail.com");
		map.put("password", "Test@123");
		
		HashMap <String,String> map1 = new HashMap<String,String>();
		map1.put("email", "manohar456@gmail.com");
		map1.put("password", "Test@123");
		
		Object[][] obj = {{map},{map}};

		return obj;
	}
	
	@DataProvider 	
	public Object[][] getData2() throws IOException 
	{
		List<HashMap<String,String>> data = getJsonDataToMap();
		
		Object[][] obj = {{data.get(0)},{data.get(1)}};

		return obj;
	}

}
