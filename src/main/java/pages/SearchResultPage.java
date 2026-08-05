package pages;

import org.openqa.selenium.By;

public class SearchResultPage extends BasePage {

	private By productResults = By.cssSelector(".sku-title");

	public boolean isResultDisplayed() {

		return isDisplayed(productResults);

	}

	public String getFirstProductName() {
		return getText(productResults);
	}
	
	

}
