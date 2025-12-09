package SeleniumFramework2.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class NewUserRegistration extends AbstractComponents {

    WebDriver driver;

    public NewUserRegistration(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "#id_gender1")
    WebElement genderMale;

    @FindBy(css = "#password")
    WebElement passwordInput;

    @FindBy(css = "#days")
    WebElement dayDropdown;

    @FindBy(css = "#months")
    WebElement monthDropdown;

    @FindBy(css = "#years")
    WebElement yearDropdown;

    @FindBy(css = "#first_name")
    WebElement firstNameInput;

    @FindBy(css = "#last_name")
    WebElement lastNameInput;

    @FindBy(css = "#company")
    WebElement companyInput;

    @FindBy(css = "#address1")
    WebElement address1Input;

    @FindBy(css = "#address2")
    WebElement address2Input;

    @FindBy(css = "#country")
    WebElement countryDropdown;

    @FindBy(css = "#state")
    WebElement stateInput;

    @FindBy(css = "#city")
    WebElement cityInput;

    @FindBy(css = "#zipcode")
    WebElement zipcodeInput;

    @FindBy(css = "#mobile_number")
    WebElement mobileNumberInput;

    @FindBy(css = "button[data-qa='create-account']")
    WebElement createAccountButton;

    public void skipGoogleAds() {
		List<WebElement> ads = driver.findElements(By.cssSelector("iframe[id^='aswift']"));
		for (WebElement ad : ads) {
			((JavascriptExecutor) driver).executeScript("arguments[0].style.display='none';", ad);
		}

		List<WebElement> adDivs = driver.findElements(By.cssSelector("div[id^='aswift']"));
		for (WebElement adDiv : adDivs) {
			((JavascriptExecutor) driver).executeScript("arguments[0].style.display='none';", adDiv);
		}
	}
    public void userDetails(String password, String day, String month, String year,
                            String firstName, String lastName, String company,
                            String address1, String address2, String country,
                            String state, String city, String zipcode, String mobileNumber) {

        genderMale.click();
        passwordInput.sendKeys(password);

        skipGoogleAds();
        new Select(dayDropdown).selectByValue(day);
        new Select(monthDropdown).selectByVisibleText(month);
        new Select(yearDropdown).selectByVisibleText(year);

        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        companyInput.sendKeys(company);
        address1Input.sendKeys(address1);
        address2Input.sendKeys(address2);

        new Select(countryDropdown).selectByVisibleText(country);

        stateInput.sendKeys(state);
        cityInput.sendKeys(city);
        zipcodeInput.sendKeys(zipcode);
        mobileNumberInput.sendKeys(mobileNumber);

        createAccountButton.click();
    }
}
