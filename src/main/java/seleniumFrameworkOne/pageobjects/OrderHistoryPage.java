package seleniumFrameworkOne.pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumFrameworkOne.abstractComponents.AbstractComponent;

public class OrderHistoryPage extends AbstractComponent {

	WebDriver driver;
	WebDriverWait wait;

	public OrderHistoryPage(WebDriver driver, WebDriverWait wait) 
	{
		super(wait, driver);
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(driver, this);
	}
	
	//css tbody tr will return all the row elements , 8 rows including all data in that row
	@FindBy(css="tbody tr")
	List<WebElement> allOrdersInformation;
	
	//This will return all order ids on the page
	@FindBy(css = "tbody tr th")
	List<WebElement> allOrderIds;
	
	public List<String> getPlacedOrderNumbers() 
	{
	List<String>placedOrderNumbers =allOrderIds.stream().map(WebElement::getText).filter(text-> !text.isEmpty()).collect(Collectors.toList());
		return placedOrderNumbers;
	}
	
	

}
