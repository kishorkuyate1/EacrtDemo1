package SeleniumFramework2.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumFramework2.TestComponents.BaseTests;
import SeleniumFramework2.pageobjects.HomePage;
import SeleniumFramework2.pageobjects.ViewProductPage;

public class SC005 extends BaseTests {
	@Test(dataProvider="getData",groups = { "Sanity" })
	public void TC021(HashMap<String, String> input) {
		eCLandingPage.goTO();
		eCLandingPage.signIn(input.get("signupEmail"), input.get("password"));
		HomePage homePage=new HomePage(driver);
		homePage.prodPage(input.get("ProductName"));
		ViewProductPage viewProductPage=new ViewProductPage(driver);
		String alertM2= viewProductPage.addReview(input.get("signupName"), input.get("signupEmail"), input.get("Review"));
		System.out.println(alertM2);
	}

	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJSONData(System.getProperty("user.dir") + "\\src\\test\\java\\SeleniumFramework2\\data\\RegisterUser.json");
		return new Object[][] { { data.get(0) } };
	}
}
