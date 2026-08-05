package pages;

public class CheckOutPage extends BasePage{
	
	
	public boolean verifyCheckOutPage() {
		
		return getCurrentURL().contains("checkout");
		
	}

}
