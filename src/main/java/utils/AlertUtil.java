package utils;

import driver.DriverFactory;

public class AlertUtil {
	
	public static void accept() {
		
		DriverFactory.getDriver().switchTo().alert().accept();
		
	}
	
	public static void dismiss() {
		DriverFactory.getDriver().switchTo().alert().dismiss();
	}
	
	public static String getText() {
		
		return DriverFactory.getDriver().switchTo().alert().getText();
	}
	
	public static void sendKeys(String text) {
		
		DriverFactory.getDriver().switchTo().alert().sendKeys(text);
	}

}
