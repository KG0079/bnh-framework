package components;

import org.openqa.selenium.By;

import pages.BasePage;

public class SearchBarComponent extends BasePage {

	private By searchInput = By.id("gh-search-input");

	private By searchButton = By.cssSelector("button[type='submit'])");

	public void enterSearch(String product) {

		type(searchInput, product);
	}

	public void clickSearch() {
		click(searchButton);
	}

}
