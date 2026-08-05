package pages;

import org.openqa.selenium.By;

public class ProductDetailsPage extends BasePage {

	private By productTitle = By.cssSelector("h1");

	private By addToCartButton = By.cssSelector("button[data-selenium='addToCartButton']");

	public String getProductTitle() {
		return getText(productTitle);
	}

	public void addToCart() {
		click(addToCartButton);
	}

}
