package seleniumFrameworkOne.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumFrameworkOne.abstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver;
	WebDriverWait wait;

	public LandingPage(WebDriver driver, WebDriverWait wait) {
		super(wait, driver);
		this.driver = driver;
		this.wait = wait;
//		this.wait = wait;
		/*
		 * we rely on the PageFactory to instantiate the instance of the PageObject. It
		 * does this by first looking for a constructor that takes “WebDriver” as its
		 * sole argument (public SomePage(WebDriver driver) {). If this is not present,
		 * then the default constructor is called. Sometimes, however, t he PageObject
		 * depends on more than just an instance of the WebDriver interface. Should this
		 * be the case, it is possible to get the PageFactory to initialise the elements
		 * of an already constructed object:
		 */
		PageFactory.initElements(driver, this); // we can use this or below line
//		PageFactory.initElements(driver,LandingPage.class);

	}

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement userPassword;

	@FindBy(id = "login")
	WebElement submit;

	@FindBy(css = "div[role='alert']")
	WebElement errorAlert;

	public ProductsPage login(String email, String password) {
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		submit.click();
		return new ProductsPage(driver, wait);

	}

	public void gotToLandingPage(String url) {
		driver.get(url);
	}

	public String getLoginErroMessag3e() {
		waitForElementToAppear(errorAlert);
		return errorAlert.getText();
	}
}
