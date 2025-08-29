package sauceLabs.ObjectRepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage {
	
	@FindBy(xpath = "//h2[.='Thank you for your order!']") private WebElement orderText;
	@FindBy(id = "back-to-products") private WebElement backBtn;

}
