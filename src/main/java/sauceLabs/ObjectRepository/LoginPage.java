package sauceLabs.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(id= "user-name") private WebElement usernameTF;
	@FindBy(id="password") private WebElement passwordTF;
	@FindBy(id="login-button") private WebElement LoginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getUsernameTF() {
		return usernameTF;
	}

	public WebElement getPasswordTF() {
		return passwordTF;
	}

	public WebElement getLoginBtn() {
		return LoginBtn;
	}
	
	public void logInFunc(String user,String pass) {
		usernameTF.sendKeys(user);
		passwordTF.sendKeys(pass);
		LoginBtn.click();	
	}

}
