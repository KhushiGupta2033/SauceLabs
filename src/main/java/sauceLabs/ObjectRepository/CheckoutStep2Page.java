package sauceLabs.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutStep2Page {
	
	@FindBy(id = "cancel") private WebElement cancleBtn;
	@FindBy(id = "finish") private WebElement finishBtn;
	@FindBy(id = "react-burger-menu-btn") private WebElement menuBtn;
	@FindBy(xpath = "//a[@class='shopping_cart_link']") private WebElement cartBtn;
	@FindBy(id = "inventory_sidebar_link") private WebElement allItemsBtn;
	@FindBy(id = "about_sidebar_link") private WebElement aboutBtn;
	@FindBy(id = "logout_sidebar_link") private WebElement logOutBtn;
	@FindBy(id = "reset_sidebar_link") private WebElement resetBtn;
	
	public CheckoutStep2Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCancleBtn() {
		return cancleBtn;
	}

	public WebElement getFinishBtn() {
		return finishBtn;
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
