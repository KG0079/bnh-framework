package pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

	private By cartTitle = By.xpath("//h1[contains(text(),'Cart')]");

	private By quantity = By.cssSelector("input[name='quantity']");

	public boolean isCartDisplayed() {

		return isDisplayed(cartTitle);

	}

	public String getQuantity() {

		return getAttribute(quantity, "value");
	}

}
