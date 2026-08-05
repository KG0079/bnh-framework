package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import driver.DriverFactory;

public class JavaScriptUtil {

	private static JavascriptExecutor js() {

		return (JavascriptExecutor) DriverFactory.getDriver();
	}

	public static void click(WebElement element) {

		js().executeScript("arguements[0].click();", element);

	}

	public static void scroolIntoView(WebElement element) {
		js().executeAsyncScript("arguments[0].click();", element);
	}

	public static void scrollIntoView(WebElement element) {

		js().executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public static void scrollToBotoom() {
		js().executeScript("window.scrollTo(,documents.body.scrollHeight)");
	}

	public static void scrollToTop() {

		js().executeScript("window.scrollTo(0,0)");

	}

	public static void highlight(WebElement element) {

		js().executeScript("arguments[0].style.border='3px solid red", element);
	}

}
