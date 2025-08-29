package sauceLabs.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
	@FindBy(id = "first-name") private WebElement firstNameTF;
	@FindBy(id = "last-name") private WebElement lastNameTF;
	@FindBy(id = "postal-code") private WebElement postaCodeTF;
	@FindBy(id = "cancel") private WebElement cancleBtn;
	@FindBy(id = "continue") private WebElement continueBtn;
	@FindBy(id = "react-burger-menu-btn") private WebElement menuBtn;
	@FindBy(xpath = "//a[@class='shopping_cart_link']") private WebElement cartBtn;
	@FindBy(id = "inventory_sidebar_link") private WebElement allItemsBtn;
	@FindBy(id = "about_sidebar_link") private WebElement aboutBtn;
	@FindBy(id = "logout_sidebar_link") private WebElement logOutBtn;
	@FindBy(id = "reset_sidebar_link") private WebElement resetBtn;
	
	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTF() {
		return firstNameTF;
	}

	public WebElement getLastNameTF() {
		return lastNameTF;
	}

	public WebElement getPostaCodeTF() {
		return postaCodeTF;
	}

	public WebElement getCancleBtn() {
		return cancleBtn;
	}

	public WebElement getContinueBtn() {
		return continueBtn;
	}

	public WebElement getMenuBtn() {
		return menuBtn;
	}

	public WebElement getCartBtn() {
		return cartBtn;
	}

	public WebElement getAllItemsBtn() {
		return allItemsBtn;
	}

	public WebElement getAboutBtn() {
		return aboutBtn;
	}

	public WebElement getLogOutBtn() {
		return logOutBtn;
	}

	public WebElement getResetBtn() {
		return resetBtn;
	}
	
	

}
