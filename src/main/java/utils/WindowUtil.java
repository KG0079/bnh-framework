package utils;

import driver.DriverFactory;

import java.util.Set;

public class WindowUtil {

	public static void switchToNewWindow() {

		String current = DriverFactory.getDriver().getWindowHandle();

		Set<String> windows = DriverFactory.getDriver().getWindowHandles();

		for (String window : windows) {

			if (!window.equals(current)) {

				DriverFactory.getDriver().switchTo().window(window);

			}

		}

	}

	public static void switchToParent(String parent) {

		DriverFactory.getDriver().switchTo().window(parent);

	}

	public static void closeCurrentWindow() {

		DriverFactory.getDriver().close();

	}

}