package SeleniumFramework2.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class HomePage extends AbstractComponents {

	public WebDriver driver;

	public HomePage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	

	@FindBy(css = "a[href='/logout']")
	WebElement logoutBtn;

	@FindBy(css = "a[href='/products']")
	WebElement prodPbtn;

	@FindBy(xpath = "//div/p")
	List<WebElement> prodListName;

	@FindBy(css = "#search_product")
	WebElement serachBox;

	@FindBy(css = ".fa.fa-search")
	WebElement searchbut;

	@FindBy(css = "a[href='/product_details/7']")
	WebElement viewProductPg;

	@FindBy(xpath = "//p/a[@href='/view_cart']")
	WebElement viewCart;

	@FindBy(css = "#susbscribe_email")
	WebElement subTextBox;

	@FindBy(css = "#susbscribe_email")
	WebElement subserchClick;

	@FindBy(xpath = "//div[@class='alert-success alert']")
	WebElement alertMsg;

	@FindBy(css = "a[href='/view_cart']")
	WebElement cartButtonClick;

	public void cartCLick() {
		cartButtonClick.click();
	}

	public String subScriptionVer(String signupEmail) {
		Actions a = new Actions(driver);
		a.scrollToElement(subTextBox).build().perform();
		subTextBox.sendKeys(signupEmail);
		subserchClick.click();
		return alertMsg.getText();
	}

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

	public void prodPage(String ProductName) {
		waitForElementVisible(prodPbtn);
		prodPbtn.click();

		serachBox.sendKeys(ProductName);
		searchbut.click();

		skipGoogleAds();

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", viewProductPg);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewProductPg);
	}

	public void homePageLogOut() throws InterruptedException {
		Thread.sleep(5000);
		logoutBtn.click();
	}
}
