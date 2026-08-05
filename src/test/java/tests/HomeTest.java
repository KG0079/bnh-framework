package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverFactory;
import utils.JsonReader;

public class HomeTest extends BaseTest {
	
	
	
	
	@Test
	
	public void verifyHommePage() {
		
		String product=JsonReader.getValue("searchProduct");
		System.out.println(product);
		
		DriverFactory.getDriver().get("https://www.bhphotovideo.com");
				
		System.out.println(DriverFactory.getDriver().getTitle());
		
		
		
	}
	
	

}
