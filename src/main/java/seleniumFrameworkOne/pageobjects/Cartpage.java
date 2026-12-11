package seleniumFrameworkOne.pageobjects;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumFrameworkOne.abstractComponents.AbstractComponent;

public class Cartpage extends AbstractComponent {

	WebDriver driver;
	WebDriverWait wait;

	public Cartpage(WebDriver driver, WebDriverWait wait) {
		super(wait, driver);
		this.driver = driver;
		this.wait=wait;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartWrap h3 ")
	List<WebElement> prodsInCard;

	@FindBy(xpath = "//*[text()='Checkout']")
	public WebElement checkOutButton;

	public List<WebElement> getListOfProdInCart() {
		return prodsInCard;
	}

	public boolean matchesAddedItems(List<String> items) {
		boolean bool = false;
		for (String list : items) {
			bool = prodsInCard.stream().anyMatch(cart -> cart.getText().contains(list));
		}

		return bool;
	}

	public OrderPage goToCheckOutPage() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000)");
		Thread.sleep(2000);
		waitForElementToAppear(checkOutButton);
		checkOutButton.click();
		Thread.sleep(3000);
		return new OrderPage(driver,wait);

	}

	/*
	 * // Thread.sleep(2000); // figure out how to remove this line code
	 * JavascriptExecutor js = (JavascriptExecutor) driver;
	 * js.executeScript("window.scrollBy(0,5000)"); Thread.sleep(2000);
	 * wait.until(ExpectedConditions.visibilityOf(cartPage.checkOutButton));
	 * wait.until(ExpectedConditions.elementToBeClickable(cartPage.checkOutButton))
	 * .click();
	 */

}
