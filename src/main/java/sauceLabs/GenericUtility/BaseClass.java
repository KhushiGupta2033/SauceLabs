package sauceLabs.GenericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import sauceLabs.ObjectRepository.LoginPage;

/**
 * This class consists of basic configuration annotations of TestNG
 */
public class BaseClass {
	
	public WebDriverUtility webUtil= new WebDriverUtility();
	public FileUtility fUtil= new FileUtility();
	public WebDriver driver;
	
	@BeforeSuite
	public void bsConfig() {
		System.out.println("==DB connection Sucessful==");
	}
	
	@BeforeClass
	public void bcConfig() throws IOException {
		
		String BROWSER=fUtil.readDataFromPropertyFile("browser");
		String URL=fUtil.readDataFromPropertyFile("url");
		
		if(BROWSER.equalsIgnoreCase("Chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
		}
		else if(BROWSER.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		webUtil.maximizeWindow(driver);
		driver.get(URL);
		
		System.out.println("== Browser Launched==");
	}
	
	@BeforeMethod
	public void bmConfig() throws IOException, InterruptedException {
		String USERNAME=fUtil.readDataFromPropertyFile("username");
		String PASS= fUtil.readDataFromPropertyFile("password");
		
		LoginPage lp= new LoginPage(driver);
		lp.getUsernameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASS);
		lp.getLoginBtn().click();
		System.out.println("==Sign In Sucessfull=");
		Thread.sleep(2000);
	}
	
	@AfterMethod
	public void amConfig() throws InterruptedException {
		
	}

	@AfterClass
	public void acConifg() {
		
		driver.quit();
		System.out.println("==Broswer Closed==");
	}
	
	@AfterSuite
	public void asConfig() {
		System.out.println("==DB connection Ended Sucessful==");
	}

}
