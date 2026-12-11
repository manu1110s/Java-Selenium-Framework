package seleniumFrameworkOne.pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumFrameworkOne.abstractComponents.AbstractComponent;

public class OrderConfirmationPage extends AbstractComponent {

	
	//label[routerlink='/dashboard/myorders']
	//orders
	//tbody tr td label[class='ng-star-inserted']
	WebDriver driver;
	WebDriverWait wait;
	
	public OrderConfirmationPage(WebDriver driver,WebDriverWait wait)
	{
		super(wait,driver);
		this.driver=driver;
		this.wait=wait;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="label[routerlink='/dashboard/myorders']")
	WebElement ordersHistPageLink;
	
	@FindBy(css="tbody tr td label[class='ng-star-inserted']")
	List<WebElement> createdOrderNumbers;
	

	@FindBy(tagName = "h1")
	public WebElement confirmMessageElement;
	
	public OrderHistoryPage goToOrdersHistPage() 
	{
		ordersHistPageLink.click();
		OrderHistoryPage orderHistPage = new OrderHistoryPage(driver,wait);
		return orderHistPage;
		
	}
	
	public List<String> getOrderNumbers() 
	{
		
		//createdOrderNumbers.stream().filter(order-> !(order.getText()).isEmpty()).toList(); this will still return List of webelements
//		List<String>orderNumbers =createdOrderNumbers.stream().map(WebElement::getText).collect(Collectors.toList()); This will collect and return all text in list without removing spaces or other characters
		List<String>orderNumbers =createdOrderNumbers.stream().map(WebElement::getText).
				map(text->text.replace("|", "").trim()).filter(text-> !text.isEmpty()).collect(Collectors.toList());
		return orderNumbers;
	}
	
	public String getConfirmationMessage() {
		// TODO Auto-generated method stub
		return confirmMessageElement.getText();
	}

}
