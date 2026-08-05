package utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverFactory;

public class WaitUtil {

	public static WebDriverWait getWait() {
		return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

	}

	public static WebElement waitForVisibility(By locator) {

		return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));

	}

	public static WebElement waitForClickablity(By locator) {

		return getWait().until(ExpectedConditions.elementToBeClickable(locator));
	}

	public static boolean waitForTitle(String title) {

		return getWait().until(ExpectedConditions.titleContains(title));
	}

	public static boolean waitForUrl(String url) {

		return getWait().until(ExpectedConditions.urlContains(url));
	}
	
	public static List<WebElement> waitForPresence(By locator) {
		return getWait().
				until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
				
	}

}
