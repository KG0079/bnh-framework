package pages;

import org.openqa.selenium.By;

import components.HeaderComponent;
import driver.DriverFactory;

public class HomePage extends BasePage {

	private HeaderComponent header = new HeaderComponent();

	private By logo = By.cssSelector("a.logo");

	public void open() {

		DriverFactory.getDriver().get("https://www.bhphotovideo.com");
	}

	public String getPageTitle() {

		return getTitle();
	}

	public boolean isLogoDisplayed() {

		return isDisplayed(logo);
	}

	public HeaderComponent getHeader() {
		return header;
	}

}
