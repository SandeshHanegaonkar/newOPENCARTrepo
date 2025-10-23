package com.opencart.TestCases;



import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestLogger extends BaseClass {

	public static WebDriver driver;
	public static Logger logger;
	public static void main(String[] args) {

		logger= LogManager.getLogger(TestLogger.class);

		//WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.myntra.com/");
		logger.info("Logged into Myntra");
		try {
		}
		catch(Exception e) {
			System.out.print(e.getMessage());
			logger.error("Exception occured", new Exception("Element Not Found"));
		}
		finally {
			driver.quit();
			logger.info("Quitting the driver");
		}
	}	
}