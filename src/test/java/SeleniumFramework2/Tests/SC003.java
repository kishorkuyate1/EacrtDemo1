package SeleniumFramework2.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumFramework2.TestComponents.BaseTests;
import SeleniumFramework2.pageobjects.CartPage;
import SeleniumFramework2.pageobjects.HomePage;
import SeleniumFramework2.pageobjects.ViewProductPage;

public class SC003 extends BaseTests {
	@Test(dataProvider = "getData",groups = { "Sanity" })
	public void productAdditionTC008(HashMap<String, String> input) throws InterruptedException {

		eCLandingPage.goTO();
		eCLandingPage.signIn(input.get("signupEmail"), input.get("password"));
		HomePage homePage = new HomePage(driver);
		homePage.prodPage(input.get("ProductName"));
		ViewProductPage viewProductPage = new ViewProductPage(driver);
		viewProductPage.prodDetails();
		Map<String, String> prodInfo = viewProductPage.prodDetails();
		System.out.println(prodInfo);

	}
	@Test(dataProvider="getData")
	public void subScriptionTC010(HashMap<String, String> input) {
		eCLandingPage.goTO();
		eCLandingPage.signIn(input.get("signupEmail"), input.get("password"));
		HomePage homePage = new HomePage(driver);
		String msgText=homePage.subScriptionVer(input.get("signupEmail"));
		System.out.println(msgText);
		

	}
	@Test(dataProvider="getData")
	public void cartSubscribtionTC011(HashMap<String, String > input) {
		eCLandingPage.goTO();
		eCLandingPage.signIn(input.get("signupEmail"), input.get("password"));
		HomePage homePage = new HomePage(driver);
		homePage.cartCLick();
		CartPage cartPage=new CartPage(driver);
		cartPage.subCheckOnCart(input.get("signupEmail"));
		
	}

	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJSONData(
				System.getProperty("user.dir") + "\\src\\test\\java\\SeleniumFramework2\\data\\ProductDetails.json");
		return new Object[][] { { data.get(0) } };
	}
}
