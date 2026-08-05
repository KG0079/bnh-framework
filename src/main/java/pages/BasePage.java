package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import driver.DriverFactory;
import utils.WaitUtil;

public class BasePage {

	protected void click(By locator) {

		WaitUtil.waitForClickablity(locator).click();

	}

	protected void type(By Locator, String value) {

		WebElement element = WaitUtil.waitForVisibility(Locator);

		element.clear();
		element.sendKeys(value);
	}

	protected String getText(By locator) {
		return WaitUtil.waitForVisibility(locator).getText();

	}

	protected boolean isDisplayed(By locator) {

		return WaitUtil.waitForVisibility(locator).isDisplayed();
	}

	protected String getAttribute(By locator, String attribute) {

		return WaitUtil.waitForVisibility(locator).getAttribute(attribute);
	}

	protected String getTitle() {
		return DriverFactory.getDriver().getTitle();
	}

	protected String getCurrentURL() {
		return DriverFactory.getDriver().getCurrentUrl();
	}
}
