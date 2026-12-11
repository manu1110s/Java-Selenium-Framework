package seleniumFrameworkOne.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumFrameworkOne.abstractComponents.AbstractComponent;

public class ProductsPage extends AbstractComponent{
	
	WebDriver driver;
	WebDriverWait wait;
	
	public ProductsPage(WebDriver driver , WebDriverWait wait)
	{
		super(wait,driver);
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(driver,this); 

	}
	
	public ProductsPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this); 

	}
		

	@FindBy(xpath="//*[@class='card-body']")
	public List<WebElement> productscardBody; // for now we will make this public and later change it to getter and setter method for better encapsulation
	
	public By productscardBodyLocator = By.xpath("//*[@class='card-body']"); // same as above here
	
	public By productNameLocator = By.xpath(".//b");
	
	public By addToCarButtonLocator = By.xpath(".//button[@class='btn w-10 rounded']");
	
	
	@FindBy(xpath = "//*[text()=' Product Added To Cart ']")
	WebElement prodSuccessfullyAddedMessage ;
	
	public By prodSuccessfullyAddedLocator = By.xpath("//*[text()=' Product Added To Cart ']");
	
	
	@FindBy(css=".ngx-spinner-overlay")
	public WebElement spinnerOverlay;
	
	@FindBy(xpath = "//*[@routerlink='/dashboard/cart']/i")
	public WebElement cartButton;
	
	//List<WebElement> products = driver.findElements(By.xpath("//*[@class='card-body']"));
	
	public List<WebElement> getListOfProducts()
	{
		return productscardBody;
	}
	

	public boolean addProductsToCard(List<String> items)
	{
		waitForElementToAppear(productscardBodyLocator);
		boolean bool = false;
		for (String list : items) {
			WebElement prod = productscardBody.stream()
					.filter(product -> product.findElement(productNameLocator).getText().equals(list))
					.findFirst().orElse(null);
			if(prod!=null) {
			prod.findElement(addToCarButtonLocator).click();
			waitForElementToAppear(prodSuccessfullyAddedLocator);
			 bool=true;
			}
			else {bool = false; }
		}
		return bool;
	}

	public Cartpage goToCartPage() {
		//below waits are causing performance issues
		waitForElementToDisappear(spinnerOverlay);
		waitForElementToBeClickable(cartButton);
		cartButton.click();
		return new Cartpage(driver,wait);
	}
	

	
	
	

}
