package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import driver.DriverFactory;

public class BaseTest {
	
	
	@BeforeMethod
	
	@Parameters("browser")
	public void setUp() {
		
		DriverFactory.initDriver();
		
		
	}
	
	
	@AfterMethod
	public void tearDown() {
		
		DriverFactory.quitDriver();
	}

}
