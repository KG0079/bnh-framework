package components;

import org.openqa.selenium.By;

import pages.BasePage;

public class HeaderComponent extends BasePage {

	private By cartIcon = By.cssSelector("a[href*='cart']");

	private By searchBox = By.id("gh-search-input");

	public void clickCart() {

		click(cartIcon);

	}

	public void search(String product) {

		type(searchBox, product);

	}

}
