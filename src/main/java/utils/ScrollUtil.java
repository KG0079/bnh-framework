package utils;

import driver.DriverFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ScrollUtil {

	private static JavascriptExecutor js() {
		return (JavascriptExecutor) DriverFactory.getDriver();
	}

	public static void scrollDown() {

		js().executeScript("window.scrollBy(0,500)");

	}

	public static void scrollUp() {

		js().executeScript("window.scrollBy(0,-500)");

	}

	public static void scrollBy(int x, int y) {

		js().executeScript("window.scrollBy(arguments[0],arguments[1])", x, y);

	}

	public static void scrollToElement(WebElement element) {

		js().executeScript("arguments[0].scrollIntoView(true)", element);
	}
}
