package SeleniumFramework2.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumFramework2.TestComponents.BaseTests;
import SeleniumFramework2.pageobjects.ContactUSPage;

public class SC002 extends BaseTests{
	
	@Test(dataProvider="getData")
	public void TC001ContactUs(HashMap<String, String> input) {
		
        eCLandingPage.goTO();
        ContactUSPage contactUSPage=new ContactUSPage(driver);
        contactUSPage.formFill(input.get("Name"), input.get("EmailID"), input.get("subject"), input.get("msgText"),input.get("filePath"));
		
	}
	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String,String>> data=getJSONData(System.getProperty("user.dir")+
		"\\src\\test\\java\\SeleniumFramework2\\data\\ContactUs.json");
		return new Object[][] {{data.get(0)}};
	}

}
