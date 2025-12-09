package SeleniumFramework2.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumFramework2.TestComponents.BaseTests;
import SeleniumFramework2.TestComponents.RetryAnalyzer;
import SeleniumFramework2.pageobjects.ECLandingPage;
import SeleniumFramework2.pageobjects.HomePage;
import SeleniumFramework2.pageobjects.NewACConfirmation;
import SeleniumFramework2.pageobjects.NewUserRegistration;

public class SC001 extends BaseTests {

    @Test(dataProvider = "getData", retryAnalyzer = RetryAnalyzer.class, groups= {"Sanity"})
    public void registerNewUser(HashMap<String, String> input) {
        eCLandingPage.signUp(input.get("signupName"), input.get("signupEmail"));

        NewUserRegistration newUserRegistration = new NewUserRegistration(driver);
        newUserRegistration.userDetails(
                input.get("password"), input.get("day"), input.get("month"), input.get("year"),
                input.get("firstName"), input.get("lastName"), input.get("company"),
                input.get("address1"), input.get("address2"), input.get("country"),
                input.get("state"), input.get("city"), input.get("zipcode"),
                input.get("mobileNumber");
                System.out.println("Hellow");
        );

        NewACConfirmation newACConfirmation = new NewACConfirmation(driver);
        newACConfirmation.confirmMsg();
    }

    @Test(dataProvider = "getData", groups = { "Sanity" }, dependsOnMethods="registerNewUser")
    public void TC002LogWVU(HashMap<String, String> input) {
        eCLandingPage.goTO();
        String userName = eCLandingPage.signIn(input.get("signupEmail"), input.get("password"));
        System.out.println("You Successfully logged in as " + userName);
    }

    @Test(dataProvider = "getData")
    public void TC003LogWIVUP(HashMap<String, String> input) {
        eCLandingPage.goTO();
        String invalidMsg = eCLandingPage.signIn(input.get("IVUserN"), input.get("IVUserP"));
        System.out.println("Invalid message: " + invalidMsg);
    }

    @Test(dataProvider = "getData",groups = { "Sanity" },dependsOnMethods="registerNewUser")
    public void TC004Logout(HashMap<String, String> input) throws InterruptedException {
        eCLandingPage.goTO();
        String userName = eCLandingPage.signIn(input.get("signupEmail"), input.get("password"));
        System.out.println("You Successfully logged in as " + userName);

        HomePage homePage = new HomePage(driver);
        homePage.homePageLogOut();
    }

    @Test(dataProvider = "getData",dependsOnMethods="registerNewUser")
    public void TC005NewReWOldUP(HashMap<String, String> input) {
        eCLandingPage.goTO();
        eCLandingPage.signUp(input.get("signupName"), input.get("signupEmail"));
        String msgv2 = eCLandingPage.invalidmsgRegi();
        System.out.println(msgv2);
    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> data = getJSONData(
                System.getProperty("user.dir") + "\\src\\test\\java\\SeleniumFramework2\\data\\RegisterUser.json"
        );

        Object[][] returnData = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            returnData[i][0] = data.get(i);
        }
        return returnData;
    }
}
