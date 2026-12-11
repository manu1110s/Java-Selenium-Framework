package seleniumFrameworkOne.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {

	WebDriver driver;
	WebDriverWait wait;
	public OrderConfirmationPage ordConfPage;

	public OrderPage(WebDriver driver, WebDriverWait wait) {

		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(driver, this);
	}

	/*
	 * Actions action = new Actions(driver); action.sendKeys(driver.findElement(By.
	 * cssSelector("input[placeholder='Select Country']")), "india").build()
	 * .perform(); wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.
	 * xpath("//*[text()=' India']"))));
	 * action.moveToElement(driver.findElement(By.xpath("//*[text()=' India']"))).
	 * click().build().perform();
	 * driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).
	 * click();
	 */

	@FindBy(css = "input[placeholder='Select Country']")
	WebElement inputCountry;

	@FindBy(xpath = "//*[text()=' India']") // code later to generalise the country
	WebElement selectCountry;

	@FindBy(css = ".btnn.action__submit.ng-star-inserted")
	public WebElement placeOrderButton;
//
//	@FindBy(tagName = "h1")
//	public WebElement confirmMessageElement;

	public void selectCountry(String country) {
		Actions action = new Actions(driver);
		action.sendKeys(inputCountry, country).build().perform();
		wait.until(ExpectedConditions.visibilityOf(selectCountry));
		action.moveToElement(selectCountry).click().build().perform();

	}

//	public String getConfirmationMessage() {
//		// TODO Auto-generated method stub
//		return confirmMessageElement.getText();
//	}

	public OrderConfirmationPage placeOrder() {
		placeOrderButton.click();
		ordConfPage = new OrderConfirmationPage(driver, wait);
		return ordConfPage;

	}

}
