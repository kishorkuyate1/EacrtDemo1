package SeleniumFramework2.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumFramework2.TestComponents.BaseTests;
import SeleniumFramework2.pageobjects.CheckOutPage;
import SeleniumFramework2.pageobjects.HomePage;
import SeleniumFramework2.pageobjects.PaymentCompled;
import SeleniumFramework2.pageobjects.PaymentPage;
import SeleniumFramework2.pageobjects.ViewProductPage;

public class SC004 extends BaseTests{

	@Test(dataProvider="getData",groups = { "Sanity" })
	public void addProductTOcart(HashMap<String, String> input) throws InterruptedException {
		eCLandingPage.goTO();
		eCLandingPage.signIn(input.get("signupEmail"), input.get("password"));
		HomePage homePage = new HomePage(driver);
		homePage.prodPage(input.get("ProductName"));
		ViewProductPage viewProductPage =new ViewProductPage(driver);
		List<String> msg=viewProductPage.addProdToCart();
		System.out.println(msg);
		CheckOutPage checkOutPage=new CheckOutPage(driver);
		checkOutPage.checkOutPageD(input.get("Note"));
		PaymentPage paymentPage=new PaymentPage(driver);
		paymentPage.submitTest(input.get("NameOnCard"), input.get("CardNo"), input.get("CVC"), input.get("ExpMonth"), input.get("ExpYear"));
		PaymentCompled PaymentCompled=new PaymentCompled(driver);
		String msgd=PaymentCompled.orderPlaced();
		System.out.println(msgd);
	}
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data=getJSONData(System.getProperty("user.dir")+"\\src\\test\\java\\SeleniumFramework2\\data\\ProductDetails.json");
		return new Object[][] {{data.get(0)}};
	}
}
