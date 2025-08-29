package sauceLabs.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage {

	@FindBy(xpath = "//div[@class='inventory_item_name ' and contains(.,'Backpack')]")
	private WebElement backPackText;
	@FindBy(linkText = "Sauce Labs Bike Light")
	private WebElement bikeLightText;
	@FindBy(linkText = "Sauce Labs Bolt T-Shirt")
	private WebElement boltTShirtText;
	@FindBy(linkText = "Sauce Labs Fleece Jacket")
	private WebElement jacketText;
	@FindBy(linkText = "Sauce Labs Onesie")
	private WebElement onesieText;
	@FindBy(linkText = "Test.allTheThings() T-Shirt (Red)")
	private WebElement redTShirtText;
	@FindBy(id = "react-burger-menu-btn")
	private WebElement menuBtn;
	@FindBy(xpath = "//a[@class='shopping_cart_link']")
	private WebElement cartBtn;
	@FindBy(id = "inventory_sidebar_link")
	private WebElement allItemsBtn;
	@FindBy(id = "about_sidebar_link")
	private WebElement aboutBtn;
	@FindBy(id = "logout_sidebar_link")
	private WebElement logOutBtn;
	@FindBy(id = "reset_sidebar_link")
	private WebElement resetBtn;
	@FindBy(xpath = "//button[.='Add to cart']")
	private WebElement addtoCartBtn;

	public InventoryPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getBackPackText() {
		return backPackText;
	}

	public WebElement getBikeLightText() {
		return bikeLightText;
	}

	public WebElement getBoltTShirtText() {
		return boltTShirtText;
	}

	public WebElement getJacketText() {
		return jacketText;
	}

	public WebElement getOnesieText() {
		return onesieText;
	}

	public WebElement getRedTShirtText() {
		return redTShirtText;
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
	

	public WebElement getAddtoCartBtn() {
		return addtoCartBtn;
	}

}
