package testScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import sauceLabs.GenericUtility.BaseClass;
import sauceLabs.ObjectRepository.InventoryPage;

public class SauceLabsTC_01 extends BaseClass{
	
	@Test
	public void SauceLabs() throws EncryptedDocumentException, IOException, InterruptedException  {
		InventoryPage ip= new InventoryPage(driver);
		String PRODUCT=fUtil.readDataFromExcel("Products", 1,2);
		String expectedData=ip.getBackPackText().getText();
		
		if(PRODUCT.equalsIgnoreCase(expectedData)) {
			ip.getAddtoCartBtn().click(); 
		Thread.sleep(6000);
			System.out.println("Click button verified");
		}
	   
		
		
		

	}

}
