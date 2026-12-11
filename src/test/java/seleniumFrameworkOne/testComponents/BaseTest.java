package seleniumFrameworkOne.testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import seleniumFrameworkOne.pageobjects.LandingPage;

public class BaseTest {

	public WebDriver driver;
	public WebDriverWait wait;
	public String url;
	public LandingPage landingPage;

	public WebDriver initializeDriver() throws IOException {
		Properties properties = new Properties();
		FileInputStream fileInputStream = new FileInputStream(System.getProperty("user.dir")
				+ "\\src\\main\\java\\seleniumFrameworkOne\\resources\\GlobalData.properties");
		properties.load(fileInputStream);
		// String browserName = properties.getProperty("browser"); // this is will get
		// data from file mentioned above as GLobalData file
		url = properties.getProperty("url");// this is will get data from file mentioned above as GLobalData file
		// System.getproperty will get it from maven from cmd

		/***
		 * The Java ternary operator (? :) is a shorthand way to write a simple if-else
		 * statement that evaluates a boolean condition and returns one of two values.
		 * It is the only operator in Java that takes three operands.
		 **/
		String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
				: properties.getProperty("browser");

		if (browserName.toLowerCase().contains("chrome")) {
		
			
			if(browserName.equalsIgnoreCase("chrome"))
			{
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\manoh\\drivers\\chromedriver.exe");
				driver = new ChromeDriver();
				driver.manage().window().maximize();
			}
			if (browserName.toLowerCase().contains("headless")) {
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\manoh\\drivers\\chromedriver.exe");
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--headless=new");
				options.addArguments("--window-size=1440,900");
				driver = new ChromeDriver(options);
			}

			
			// driver.manage().window().setSize(new Dimension(1440, 900));

		} else if (browserName.equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.gecko.driver", "C:\\Users\\manoh\\drivers\\geckodriver.exe");
			driver = new FirefoxDriver();
			driver.manage().window().maximize();// this will override the setSize or adding arguments for window size . that is why for headless we are not 
			// having this code line
		}

		else if (browserName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\manoh\\drivers\\msedgedriver.exe");
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wait = new WebDriverWait(driver,
				Duration.ofSeconds(Integer.parseInt(properties.getProperty("explicitWaitTime"))));
		return driver;

	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeDriver();
		landingPage = new LandingPage(driver, wait);
		landingPage.gotToLandingPage(url);
		return landingPage;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}

	public List<HashMap<String, String>> getJsonDataToMap() throws IOException {
		// read json to String
		String jsonContent = FileUtils.readFileToString(new File(
				"C:\\Users\\manoh\\eclipse-workspace\\SeleniumFrameworkOne\\src\\test\\java\\seleniumFrameworkOne\\data\\PurchaseOrder.json"),
				StandardCharsets.UTF_8);
		// String to HashMap import maven dependency for jackson databind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;

	}

	public String getScreenShot(String testCaseName, WebDriver driver) throws IOException {

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(System.getProperty("user.dir") + "\\reports\\" + testCaseName + ".png"));
		return System.getProperty("user.dir") + "\\reports\\" + testCaseName + ".png";

	}
}
