package utills;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	
	public void initDriver() {
		
		ConfigReader.loadConfig();
		String browser = ConfigReader.getProperty("browser");
		System.out.println("Thread ID: "+ Thread.currentThread().getId());
		System.out.println("Browser: " + browser);
		
		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			tlDriver.set(new ChromeDriver());
			
		} else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			tlDriver.set(new EdgeDriver());
		}
		
		getDriver().manage().window().maximize();	
	}
	
	public String takeScreenshot(String testName) {
		
		String path = "target/screenshot/" +testName+ ".png";
		
		try {
			File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(path));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return path;
	}
	
	public void quitDriver() {
		if(getDriver()!=null) {
			getDriver().quit();
			tlDriver.remove();
		}

	}

}
