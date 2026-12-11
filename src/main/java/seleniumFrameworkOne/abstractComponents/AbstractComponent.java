package seleniumFrameworkOne.abstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	
	/// Here we implement all the reusable code, we can as well call this reusable libraries or utilities
	
	//wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[text()=' Product Added To Cart ']"))));
	
	WebDriverWait wait;
	WebDriver driver;
	
	public  AbstractComponent(WebDriverWait wait, WebDriver driver) {

		this.driver=driver;
		this.wait = wait;
	}
	public  AbstractComponent(WebDriver driver) {

		this.driver=driver;

	}
	

	
	public void waitForElementToAppear(By findBy)
	{
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(findBy)));
	}
	
	
	public void waitForElementToAppear(WebElement element)
	{
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitForElementToDisappear(WebElement element)
	{
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	public void waitForElementToBeClickable(WebElement element)
	{
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	//right now i think its a bad idea to write reusable code for iterating through list as after iterating we perform unique operations on different list items.
	//IF there is generic options we perform on list the we can write it later
//	public void iterateThroughList(List<Object> list)
//	{
//		for(Object obj: list)
//		{
//			
//		}
//	}

}
