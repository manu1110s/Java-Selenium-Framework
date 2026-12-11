package seleniumFrameworkOne.tests;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException  {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manoh\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("manohar123@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Test@123");
		driver.findElement(By.id("login")).click();
//		List<String> items = new ArrayList<String>();
		String[] items = {"ADIDAS ORIGINAL","ZARA COAT 3"};
		Arrays.asList(items);
		List<WebElement> products = driver.findElements(By.xpath("//*[@class='card-body']"));
//		for(WebElement e : products)
//		{
//			
//			System.out.println(e.findElement(By.tagName("b")).getText());
//		}
		/// Here below you are filtering the element by a different element , final result will be the products ELEMENT not the filtered one
		/// Also, USEDOT.// for xpath when trying to find an element using another element
		for(String list:items) {
			WebElement prod = products.stream().filter(product->product.findElement(By.xpath(".//b")).getText().equals(list)).findFirst().orElse(null);
			System.out.println(prod.getText());
			////*[@class='card-body']//button[@class='btn w-10 rounded']
			System.out.println(prod.findElement(By.xpath(".//button[@class='btn w-10 rounded']")).getText());
			prod.findElement(By.xpath(".//button[@class='btn w-10 rounded']")).click();
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[text()=' Product Added To Cart ']"))));
			//*[text()=' Product Added To Cart ']
			
		}
//		Thread.sleep(5000);
//		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@routerlink='/dashboard/cart']/i")))).click();
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ngx-spinner-overlay"))));		
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//*[@routerlink='/dashboard/cart']/i")))).click();
		
		
		boolean bool = false;
		List<WebElement> cartItems = driver.findElements(By.cssSelector(".cartWrap h3 "));
		for(String list : items) 
		{
			 bool = cartItems.stream().anyMatch(cart->cart.getText().contains(list));
		}
		System.out.println(bool);
		Assert.assertTrue(bool);
		Thread.sleep(3000);
	//	driver.findElement(By.xpath("//*[text()='Checkout']")).click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//*[text()='Checkout']")))).click();
		//input[placeholder='Select Country']
		//*[text()=' India']
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), "india").build().perform();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[text()=' India']"))));
		action.moveToElement(driver.findElement(By.xpath("//*[text()=' India']"))).click().build().perform();
		driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();
		String confirmationMessage = driver.findElement(By.tagName("h1")).getText();
		System.out.println(confirmationMessage);
		Assert.assertTrue(confirmationMessage.toLowerCase().equalsIgnoreCase("Thankyou for the order."));
		driver.close();
		
		

	}

}
